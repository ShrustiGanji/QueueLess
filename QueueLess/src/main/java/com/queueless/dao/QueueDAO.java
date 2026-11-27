package com.queueless.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.queueless.model.QueueCreateResult;
import com.queueless.model.Queue;
import com.queueless.util.DBConnection;

public class QueueDAO {

	public QueueCreateResult createQueue(Queue queue) {

	    String sql = "INSERT INTO queues (service_id, queue_date, status) "
	               + "VALUES (?, ?, ?)";

	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement statement = connection.prepareStatement(sql)) {

	        statement.setInt(1, queue.getServiceId());
	        statement.setDate(2, queue.getQueueDate());
	        statement.setString(3, queue.getStatus());

	        int rowsInserted = statement.executeUpdate();

	        if (rowsInserted > 0) {
	            return new QueueCreateResult(
	                    true,
	                    "Queue created successfully!"
	            );
	        }

	        return new QueueCreateResult(
	                false,
	                "Queue creation failed."
	        );

	    } catch (java.sql.SQLIntegrityConstraintViolationException e) {

	        return new QueueCreateResult(
	                false,
	                "A queue already exists for this service on this date."
	        );

	    } catch (Exception e) {

	        e.printStackTrace();

	        return new QueueCreateResult(
	                false,
	                "Unable to create queue due to a database error."
	        );
	    }
	}
    public int getOpenQueueId(int serviceId) {

        String sql = "SELECT queue_id "
                   + "FROM queues "
                   + "WHERE service_id = ? "
                   + "AND queue_date = CURDATE() "
                   + "AND status = 'OPEN'";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, serviceId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("queue_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
    
    public List<Queue> getOpenQueues() {

        List<Queue> queues = new ArrayList<>();

        String sql = "SELECT q.queue_id, q.service_id, "
                   + "s.service_name, q.queue_date, q.status "
                   + "FROM queues q "
                   + "JOIN services s "
                   + "ON q.service_id = s.service_id "
                   + "WHERE q.status = 'OPEN' "
                   + "ORDER BY q.queue_date ASC";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                Queue queue = new Queue();

                queue.setQueueId(
                    resultSet.getInt("queue_id")
                );

                queue.setServiceId(
                    resultSet.getInt("service_id")
                );

                queue.setServiceName(
                    resultSet.getString("service_name")
                );

                queue.setQueueDate(
                    resultSet.getDate("queue_date")
                );

                queue.setStatus(
                    resultSet.getString("status")
                );

                queues.add(queue);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return queues;
    }
    


public boolean closeQueue(int queueId) {

    String sql =
            "UPDATE queues " +
            "SET status = 'CLOSED' " +
            "WHERE queue_id = ? " +
            "AND status = 'OPEN' " +
            "AND NOT EXISTS (" +
            "    SELECT 1 FROM queue_entries " +
            "    WHERE queue_entries.queue_id = queues.queue_id " +
            "    AND queue_entries.status IN ('CALLED', 'WAITING')" +
            ")";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setInt(1, queueId);

        int rowsUpdated = statement.executeUpdate();

        return rowsUpdated > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


public List<Queue> getAllQueues() {

    List<Queue> queues = new ArrayList<>();

    String sql =
            "SELECT q.queue_id, q.service_id, " +
            "s.service_name, q.queue_date, q.status " +
            "FROM queues q " +
            "JOIN services s " +
            "ON q.service_id = s.service_id " +
            "ORDER BY q.queue_date DESC, q.queue_id DESC";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {

            Queue queue = new Queue();

            queue.setQueueId(resultSet.getInt("queue_id"));
            queue.setServiceId(resultSet.getInt("service_id"));
            queue.setServiceName(
                    resultSet.getString("service_name"));
            queue.setQueueDate(
                    resultSet.getDate("queue_date"));
            queue.setStatus(resultSet.getString("status"));

            queues.add(queue);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return queues;
}


public boolean cancelQueue(int queueId) {

    String lockSql =
            "SELECT status FROM queues " +
            "WHERE queue_id = ? FOR UPDATE";

    String calledSql =
            "SELECT entry_id FROM queue_entries " +
            "WHERE queue_id = ? AND status = 'CALLED'";

    String cancelEntriesSql =
            "UPDATE queue_entries " +
            "SET status = 'CANCELLED' " +
            "WHERE queue_id = ? AND status = 'WAITING'";

    String cancelQueueSql =
            "UPDATE queues SET status = 'CANCELLED' " +
            "WHERE queue_id = ? AND status = 'OPEN'";

    try (Connection connection = DBConnection.getConnection()) {

        connection.setAutoCommit(false);

        try {
            // Lock the queue while cancelling it
            try (PreparedStatement statement =
                    connection.prepareStatement(lockSql)) {

                statement.setInt(1, queueId);

                try (ResultSet rs = statement.executeQuery()) {
                    if (!rs.next() ||
                        !"OPEN".equals(rs.getString("status"))) {
                        connection.rollback();
                        return false;
                    }
                }
            }

            // Do not cancel if a customer is currently called
            try (PreparedStatement statement =
                    connection.prepareStatement(calledSql)) {

                statement.setInt(1, queueId);

                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        connection.rollback();
                        return false;
                    }
                }
            }

            // Cancel all waiting customers
            try (PreparedStatement statement =
                    connection.prepareStatement(cancelEntriesSql)) {

                statement.setInt(1, queueId);
                statement.executeUpdate();
            }

            // Cancel the queue
            try (PreparedStatement statement =
                    connection.prepareStatement(cancelQueueSql)) {

                statement.setInt(1, queueId);

                if (statement.executeUpdate() == 0) {
                    connection.rollback();
                    return false;
                }
            }

            connection.commit();
            return true;

        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


public boolean reopenQueue(int queueId) {

    String sql =
            "UPDATE queues " +
            "SET status = 'OPEN' " +
            "WHERE queue_id = ? " +
            "AND status = 'CLOSED' " +
            "AND queue_date = CURDATE() " +
            "AND EXISTS (" +
            "    SELECT 1 FROM services s " +
            "    WHERE s.service_id = queues.service_id " +
            "    AND s.status = 'ACTIVE'" +
            ")";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setInt(1, queueId);

        return statement.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}