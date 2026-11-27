package com.queueless.service;

import java.util.List;

import java.sql.Date;

import com.queueless.dao.QueueDAO;
import com.queueless.dao.QueueEntryDAO;
import com.queueless.model.Queue;
import com.queueless.model.QueueEntry;
import com.queueless.model.QueueCreateResult;
import com.queueless.dao.ServiceDAO;
import com.queueless.model.QueueCreateResult;

public class QueueService {

    private QueueDAO queueDAO = new QueueDAO();

    private QueueEntryDAO queueEntryDAO =
            new QueueEntryDAO();
    
    private ServiceDAO serviceDAO = new ServiceDAO();

    public QueueCreateResult createQueue(Queue queue) {

        if (queue.getServiceId() <= 0) {
            return new QueueCreateResult(
                    false,
                    "Invalid service."
            );
        }

        if (queue.getQueueDate() == null) {
            return new QueueCreateResult(
                    false,
                    "Queue date is required."
            );
        }
        
        if (queue.getQueueDate().before(Date.valueOf(java.time.LocalDate.now()))) {
            return new QueueCreateResult(
                    false,
                    "Queue date cannot be in the past."
            );
        }

        if (!serviceDAO.isServiceActive(queue.getServiceId())) {
            return new QueueCreateResult(
                    false,
                    "This service is inactive. Queue cannot be created."
            );
        }
        
        queue.setStatus("OPEN");

        return queueDAO.createQueue(queue);
    }

    public List<Queue> getOpenQueues() {

        return queueDAO.getOpenQueues();
    }

    public QueueEntry getCalledEntry(int queueId) {

        if (queueId <= 0) {
            return null;
        }

        return queueEntryDAO.getCalledEntry(queueId);
    }
    
    public boolean closeQueue(int queueId) {

        if (queueId <= 0) {
            return false;
        }

        return queueDAO.closeQueue(queueId);
    }
    
    public boolean cancelQueue(int queueId) {
        if (queueId <= 0) {
            return false;
        }

        return queueDAO.cancelQueue(queueId);
    }
    
    public boolean reopenQueue(int queueId) {
        if (queueId <= 0) {
            return false;
        }

        return queueDAO.reopenQueue(queueId);
    }
    
    public List<Queue> getAllQueues() {
        return queueDAO.getAllQueues();
    }
    
    public int getOpenQueueId(int serviceId) {
        if (serviceId <= 0) {
            return -1;
        }

        return queueDAO.getOpenQueueId(serviceId);
    }
}