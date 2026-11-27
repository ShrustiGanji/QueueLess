package com.queueless.model;

import java.sql.Date;
import com.queueless.model.QueueEntry;

public class Queue {

    private int queueId;
    private int serviceId;
    private Date queueDate;
    private String status;
    private String serviceName;
    private QueueEntry calledEntry;

    public Queue() {
    }

    public Queue(int serviceId, Date queueDate, String status) {
        this.serviceId = serviceId;
        this.queueDate = queueDate;
        this.status = status;
    }

    public int getQueueId() {
        return queueId;
    }

    public void setQueueId(int queueId) {
        this.queueId = queueId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public Date getQueueDate() {
        return queueDate;
    }

    public void setQueueDate(Date queueDate) {
        this.queueDate = queueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
    
    public QueueEntry getCalledEntry() {
        return calledEntry;
    }

    public void setCalledEntry(QueueEntry calledEntry) {
        this.calledEntry = calledEntry;
    }
}