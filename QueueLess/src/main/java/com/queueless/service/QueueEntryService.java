
package com.queueless.service;

import java.util.ArrayList;
import java.util.List;

import com.queueless.dao.QueueEntryDAO;
import com.queueless.model.QueueEntry;
import com.queueless.model.QueueJoinResult;

public class QueueEntryService {

    private final QueueEntryDAO queueEntryDAO =
            new QueueEntryDAO();

    // JOIN QUEUE
    public QueueJoinResult joinQueue(QueueEntry entry) {

        if (entry == null) {
            return new QueueJoinResult(false, "Invalid entry.");
        }

        if (entry.getQueueId() <= 0) {
            return new QueueJoinResult(false, "Invalid queue.");
        }

        if (entry.getUserId() <= 0) {
            return new QueueJoinResult(false, "Invalid user.");
        }

        return queueEntryDAO.joinQueueTransaction(entry);
    }

    // GET ACTIVE ENTRY
    public QueueEntry getActiveEntryByUser(int userId) {

        if (userId <= 0) {
            return null;
        }

        return queueEntryDAO.getActiveEntryByUser(userId);
    }

    // GET QUEUE POSITION
    public int getQueuePosition(int queueId, int tokenNumber) {

        if (queueId <= 0 || tokenNumber <= 0) {
            return -1;
        }

        return queueEntryDAO.getQueuePosition(
                queueId,
                tokenNumber
        );
    }

    // CALL NEXT CUSTOMER
    public QueueEntry callNextCustomer(int queueId) {

        if (queueId <= 0) {
            return null;
        }

        // Entire operation is handled by one DAO transaction.
        return queueEntryDAO.callNextCustomerTransaction(queueId);
    }

    // SERVE CUSTOMER
    public boolean serveCustomer(int entryId) {

        if (entryId <= 0) {
            return false;
        }

        return queueEntryDAO.serveCustomer(entryId);
    }

    // CANCEL QUEUE ENTRY
    public boolean cancelEntry(int entryId, int userId) {

        if (entryId <= 0 || userId <= 0) {
            return false;
        }

        return queueEntryDAO.cancelEntry(entryId, userId);
    }

    // GET QUEUE HISTORY
    public List<QueueEntry> getQueueHistoryByUser(int userId) {

        if (userId <= 0) {
            return new ArrayList<>();
        }

        return queueEntryDAO.getQueueHistoryByUser(userId);
    }
}
