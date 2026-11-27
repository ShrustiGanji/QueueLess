package com.queueless.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.queueless.model.DashboardStats;
import com.queueless.util.DBConnection;

public class DashboardDAO {

    public DashboardStats getDashboardStats() {

        DashboardStats stats = new DashboardStats();

        String totalServicesSQL =
                "SELECT COUNT(*) FROM services";

        String activeServicesSQL =
                "SELECT COUNT(*) FROM services WHERE status = 'ACTIVE'";

        String openQueuesSQL =
                "SELECT COUNT(*) FROM queues WHERE status = 'OPEN'";

        String waitingCustomersSQL =
                "SELECT COUNT(*) FROM queue_entries WHERE status = 'WAITING'";

        String servedTodaySQL =
                "SELECT COUNT(*) FROM queue_entries " +
                "WHERE status = 'SERVED' " +
                "AND DATE(joined_at) = CURDATE()";

        String cancelledTodaySQL =
                "SELECT COUNT(*) FROM queue_entries " +
                "WHERE status = 'CANCELLED' " +
                "AND DATE(joined_at) = CURDATE()";
        
        String calledCustomersSQL =
                "SELECT COUNT(*) FROM queue_entries WHERE status = 'CALLED'";

        try (Connection connection = DBConnection.getConnection()) {

            try (PreparedStatement statement =
                    connection.prepareStatement(totalServicesSQL);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    stats.setTotalServices(resultSet.getInt(1));
                }
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(activeServicesSQL);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    stats.setActiveServices(resultSet.getInt(1));
                }
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(openQueuesSQL);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    stats.setOpenQueues(resultSet.getInt(1));
                }
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(waitingCustomersSQL);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    stats.setCustomersWaiting(resultSet.getInt(1));
                }
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(servedTodaySQL);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    stats.setCustomersServedToday(resultSet.getInt(1));
                }
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(cancelledTodaySQL);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    stats.setCustomersCancelledToday(resultSet.getInt(1));
                }
            }
            
            try (PreparedStatement statement =
                    connection.prepareStatement(calledCustomersSQL);
                 ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    stats.setCustomersCalled(resultSet.getInt(1));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return stats;
    }
}