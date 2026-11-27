package com.queueless.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.queueless.model.Service;
import com.queueless.util.DBConnection;

public class ServiceDAO {

    public boolean createService(Service service) {

        String sql = "INSERT INTO services "
                   + "(service_name, description, status) "
                   + "VALUES (?, ?, ?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, service.getServiceName());
            statement.setString(2, service.getDescription());
            statement.setString(3, service.getStatus());

            int rowsInserted = statement.executeUpdate();

            return rowsInserted > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Service> getActiveServices() {

        List<Service> services = new ArrayList<>();

        String sql = "SELECT * FROM services WHERE status = 'ACTIVE'";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                Service service = new Service();

                service.setServiceId(
                    resultSet.getInt("service_id")
                );

                service.setServiceName(
                    resultSet.getString("service_name")
                );

                service.setDescription(
                    resultSet.getString("description")
                );

                service.setStatus(
                    resultSet.getString("status")
                );

                services.add(service);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return services;
    }
    
    public boolean isServiceActive(int serviceId) {

        String sql = "SELECT status FROM services WHERE service_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, serviceId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return "ACTIVE".equals(resultSet.getString("status"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}