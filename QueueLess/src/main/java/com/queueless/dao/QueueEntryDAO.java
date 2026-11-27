package com.queueless.dao;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.queueless.model.QueueEntry;
import com.queueless.model.QueueJoinResult;
import com.queueless.util.DBConnection;

public class QueueEntryDAO {

    public int getNextTokenNumber(int queueId) {

        String sql = "SELECT COALESCE(MAX(token_number), 0) + 1 "
                   + "FROM queue_entries WHERE queue_id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, queueId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 1;
    }

    public boolean joinQueue(QueueEntry entry) {

        String sql = "INSERT INTO queue_entries "
                   + "(queue_id, user_id, token_number, status) "
                   + "VALUES (?, ?, ?, ?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, entry.getQueueId());
            statement.setInt(2, entry.getUserId());
            statement.setInt(3, entry.getTokenNumber());
            statement.setString(4, entry.getStatus());

            int rowsInserted = statement.executeUpdate();

            return rowsInserted > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean hasActiveEntry(int queueId, int userId) {

        String sql = "SELECT COUNT(*) "
                   + "FROM queue_entries "
                   + "WHERE queue_id = ? "
                   + "AND user_id = ? "
                   + "AND status IN ('WAITING', 'CALLED')";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, queueId);
            statement.setInt(2, userId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public QueueEntry getActiveEntryByUser(int userId) {

        String sql = "SELECT * FROM queue_entries "
                   + "WHERE user_id = ? "
                   + "AND status IN ('WAITING', 'CALLED') "
                   + "ORDER BY joined_at DESC "
                   + "LIMIT 1";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, userId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                QueueEntry entry = new QueueEntry();

                entry.setEntryId(resultSet.getInt("entry_id"));
                entry.setQueueId(resultSet.getInt("queue_id"));
                entry.setUserId(resultSet.getInt("user_id"));
                entry.setTokenNumber(resultSet.getInt("token_number"));
                entry.setStatus(resultSet.getString("status"));
                entry.setJoinedAt(resultSet.getTimestamp("joined_at"));

                return entry;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public int getQueuePosition(int queueId, int tokenNumber) {

        String sql = "SELECT COUNT(*) "
                   + "FROM queue_entries "
                   + "WHERE queue_id = ? "
                   + "AND token_number < ? "
                   + "AND status IN ('WAITING', 'CALLED')";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, queueId);
            statement.setInt(2, tokenNumber);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt(1) + 1;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
    
    public QueueEntry getNextWaitingEntry(int queueId) {

        String sql = "SELECT * FROM queue_entries "
                   + "WHERE queue_id = ? "
                   + "AND status = 'WAITING' "
                   + "ORDER BY token_number ASC "
                   + "LIMIT 1";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, queueId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                QueueEntry entry = new QueueEntry();

                entry.setEntryId(resultSet.getInt("entry_id"));
                entry.setQueueId(resultSet.getInt("queue_id"));
                entry.setUserId(resultSet.getInt("user_id"));
                entry.setTokenNumber(resultSet.getInt("token_number"));
                entry.setStatus(resultSet.getString("status"));
                entry.setJoinedAt(resultSet.getTimestamp("joined_at"));

                return entry;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    

public QueueEntry callNextCustomerTransaction(int queueId) {

    String lockQueueSql =
            "SELECT queue_id FROM queues " +
            "WHERE queue_id = ? " +
            "AND status = 'OPEN' " +
            "AND queue_date = CURDATE() " +
            "FOR UPDATE";

    String calledSql =
            "SELECT entry_id FROM queue_entries " +
            "WHERE queue_id = ? " +
            "AND status = 'CALLED' " +
            "LIMIT 1";

    String nextSql =
            "SELECT * FROM queue_entries " +
            "WHERE queue_id = ? " +
            "AND status = 'WAITING' " +
            "ORDER BY token_number ASC " +
            "LIMIT 1";

    String updateSql =
            "UPDATE queue_entries " +
            "SET status = 'CALLED' " +
            "WHERE entry_id = ? " +
            "AND status = 'WAITING'";

    try (Connection connection = DBConnection.getConnection()) {

        connection.setAutoCommit(false);

        try {

            // 1. Lock the parent queue row.
            try (PreparedStatement statement =
                    connection.prepareStatement(lockQueueSql)) {

                statement.setInt(1, queueId);

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (!resultSet.next()) {
                        connection.rollback();
                        return null;
                    }
                }
            }

            // 2. Check whether another customer is already called.
            try (PreparedStatement statement =
                    connection.prepareStatement(calledSql)) {

                statement.setInt(1, queueId);

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (resultSet.next()) {
                        connection.rollback();
                        return null;
                    }
                }
            }

            // 3. Select the first waiting customer.
            QueueEntry entry = null;

            try (PreparedStatement statement =
                    connection.prepareStatement(nextSql)) {

                statement.setInt(1, queueId);

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (resultSet.next()) {

                        entry = new QueueEntry();

                        entry.setEntryId(
                                resultSet.getInt("entry_id"));

                        entry.setQueueId(
                                resultSet.getInt("queue_id"));

                        entry.setUserId(
                                resultSet.getInt("user_id"));

                        entry.setTokenNumber(
                                resultSet.getInt("token_number"));

                        entry.setStatus(
                                resultSet.getString("status"));

                        entry.setJoinedAt(
                                resultSet.getTimestamp("joined_at"));
                    }
                }
            }

            if (entry == null) {
                connection.rollback();
                return null;
            }

            // 4. Change WAITING to CALLED.
            try (PreparedStatement statement =
                    connection.prepareStatement(updateSql)) {

                statement.setInt(1, entry.getEntryId());

                int updated = statement.executeUpdate();

                if (updated != 1) {
                    connection.rollback();
                    return null;
                }
            }

            // 5. Commit transaction.
            connection.commit();

            entry.setStatus("CALLED");

            return entry;

        } catch (Exception e) {

            connection.rollback();
            e.printStackTrace();

            return null;
        }

    } catch (Exception e) {

        e.printStackTrace();
        return null;
    }
}

    
    public boolean callCustomer(int entryId) {

        String sql = "UPDATE queue_entries "
                   + "SET status = 'CALLED' "
                   + "WHERE entry_id = ? "
                   + "AND status = 'WAITING'";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, entryId);

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean serveCustomer(int entryId) {

        String sql = "UPDATE queue_entries "
                   + "SET status = 'SERVED' "
                   + "WHERE entry_id = ? "
                   + "AND status = 'CALLED'";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, entryId);

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public QueueEntry getCalledEntry(int queueId) {

        String sql = "SELECT * FROM queue_entries "
                   + "WHERE queue_id = ? "
                   + "AND status = 'CALLED' "
                   + "ORDER BY token_number ASC "
                   + "LIMIT 1";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, queueId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                QueueEntry entry = new QueueEntry();

                entry.setEntryId(
                    resultSet.getInt("entry_id")
                );

                entry.setQueueId(
                    resultSet.getInt("queue_id")
                );

                entry.setUserId(
                    resultSet.getInt("user_id")
                );

                entry.setTokenNumber(
                    resultSet.getInt("token_number")
                );

                entry.setStatus(
                    resultSet.getString("status")
                );

                entry.setJoinedAt(
                    resultSet.getTimestamp("joined_at")
                );

                return entry;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public boolean cancelEntry(int entryId, int userId) {

        String sql = "UPDATE queue_entries " +
                     "SET status = 'CANCELLED' " +
                     "WHERE entry_id = ? " +
                     "AND user_id = ? " +
                     "AND status = 'WAITING'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, entryId);
            statement.setInt(2, userId);

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<QueueEntry> getQueueHistoryByUser(int userId) {

        List<QueueEntry> history = new ArrayList<>();

        String sql = "SELECT qe.* " +
                     "FROM queue_entries qe " +
                     "WHERE qe.user_id = ? " +
                     "AND qe.status IN ('SERVED', 'CANCELLED') " +
                     "ORDER BY qe.joined_at DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                QueueEntry entry = new QueueEntry();

                entry.setEntryId(resultSet.getInt("entry_id"));
                entry.setQueueId(resultSet.getInt("queue_id"));
                entry.setUserId(resultSet.getInt("user_id"));
                entry.setTokenNumber(resultSet.getInt("token_number"));
                entry.setStatus(resultSet.getString("status"));
                entry.setJoinedAt(resultSet.getTimestamp("joined_at"));

                history.add(entry);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return history;
    }
    
    public QueueJoinResult joinQueueTransaction(QueueEntry entry) {

    	String lockQueueSql =
    	        "SELECT q.queue_id " +
    	        "FROM queues q " +
    	        "JOIN services s ON q.service_id = s.service_id " +
    	        "WHERE q.queue_id = ? " +
    	        "AND q.status = 'OPEN' " +
    	        "AND q.queue_date = CURDATE() " +
    	        "AND s.status = 'ACTIVE' " +
    	        "FOR UPDATE";

        String duplicateSql =
                "SELECT entry_id " +
                "FROM queue_entries " +
                "WHERE queue_id = ? " +
                "AND user_id = ? " +
                "AND status IN ('WAITING', 'CALLED') " +
                "LIMIT 1";

        String tokenSql =
                "SELECT COALESCE(MAX(token_number), 0) + 1 " +
                "FROM queue_entries " +
                "WHERE queue_id = ?";

        String insertSql =
                "INSERT INTO queue_entries " +
                "(queue_id, user_id, token_number, status) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // 1. Lock the queue row
                try (PreparedStatement statement =
                        connection.prepareStatement(lockQueueSql)) {

                    statement.setInt(1, entry.getQueueId());

                    try (ResultSet resultSet =
                            statement.executeQuery()) {

                    	if (!resultSet.next()) {
                    	    connection.rollback();
                    	    return new QueueJoinResult(
                    	            false,
                    	            "Queue is not open for joining today."
                    	    );
                    	}
                    }
                }

                // 2. Check for an existing active entry
                try (PreparedStatement statement =
                        connection.prepareStatement(duplicateSql)) {

                    statement.setInt(1, entry.getQueueId());
                    statement.setInt(2, entry.getUserId());

                    try (ResultSet resultSet =
                            statement.executeQuery()) {

                        if (resultSet.next()) {

                            connection.rollback();

                            return new QueueJoinResult(
                                    false,
                                    "You have already joined this queue."
                            );
                        }
                    }
                }

                // 3. Generate next token
                int nextToken;

                try (PreparedStatement statement =
                        connection.prepareStatement(tokenSql)) {

                    statement.setInt(1, entry.getQueueId());

                    try (ResultSet resultSet =
                            statement.executeQuery()) {

                        resultSet.next();

                        nextToken = resultSet.getInt(1);
                    }
                }

                // 4. Set entry details
                entry.setTokenNumber(nextToken);
                entry.setStatus("WAITING");

                // 5. Insert queue entry
                try (PreparedStatement statement =
                        connection.prepareStatement(insertSql)) {

                    statement.setInt(1, entry.getQueueId());
                    statement.setInt(2, entry.getUserId());
                    statement.setInt(3, entry.getTokenNumber());
                    statement.setString(4, entry.getStatus());

                    statement.executeUpdate();
                }

                // 6. Commit transaction
                connection.commit();

                return new QueueJoinResult(
                        true,
                        "Successfully joined queue!",
                        entry
                );

            } catch (Exception e) {

                connection.rollback();

                e.printStackTrace();

                return new QueueJoinResult(
                        false,
                        "Unable to join queue due to a database error."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            return new QueueJoinResult(
                    false,
                    "Unable to connect to the database."
            );
        }
    }
}