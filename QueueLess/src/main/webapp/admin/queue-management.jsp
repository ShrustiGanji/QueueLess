
<%@ page import="java.util.List" %>
<%@ page import="com.queueless.model.Queue" %>
<%@ page import="com.queueless.model.QueueEntry" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Queue Management</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css?v=20261118">
</head>
<body>

    <div class="container">
        <h1>Queue Management</h1>

        <%
            List<Queue> queues =
                (List<Queue>) request.getAttribute("queues");

            if (queues != null && !queues.isEmpty()) {
                for (Queue queue : queues) {
                    QueueEntry calledEntry = queue.getCalledEntry();
        %>

        <div class="container queue-card">

            <h2>Queue ID: <%= queue.getQueueId() %></h2>

            <p>
                <strong>Service:</strong>
                <%= queue.getServiceName() %>
            </p>

            <p>
                <strong>Queue Date:</strong>
                <%= queue.getQueueDate() %>
            </p>

            <p>
                <strong>Status:</strong>
                <%= queue.getStatus() %>
            </p>

            <hr>

            <h3>Currently Called Customer</h3>

            <% if (calledEntry != null) { %>

                <p>
                    <strong>Token Number:</strong>
                    <%= calledEntry.getTokenNumber() %>
                </p>

                <p>
                    <strong>Status:</strong>
                    <%= calledEntry.getStatus() %>
                </p>

            <% } else { %>

                <p>No customer is currently being served.</p>

            <% } %>

            <div class="queue-actions">

                <% if (calledEntry != null) { %>
                    <form
                        action="${pageContext.request.contextPath}/admin/serve-customer"
                        method="post">

                        <input type="hidden"
                               name="entryId"
                               value="<%= calledEntry.getEntryId() %>">

                        <button type="submit">
                            Serve Customer
                        </button>
                    </form>
                <% } %>

                <form
                    action="${pageContext.request.contextPath}/admin/call-next"
                    method="post">

                    <input type="hidden"
                           name="queueId"
                           value="<%= queue.getQueueId() %>">

                    <button type="submit">
                        Call Next Customer
                    </button>
                </form>

                <% if ("OPEN".equals(queue.getStatus())) { %>

                    <form
                        action="${pageContext.request.contextPath}/admin/close-queue"
                        method="post">

                        <input type="hidden"
                               name="queueId"
                               value="<%= queue.getQueueId() %>">

                        <button type="submit">
                            Close Queue
                        </button>
                    </form>

                    <form
                        action="${pageContext.request.contextPath}/admin/cancel-queue"
                        method="post">

                        <input type="hidden"
                               name="queueId"
                               value="<%= queue.getQueueId() %>">

                        <button type="submit">
                            Cancel Queue
                        </button>
                    </form>

                <% } %>

            </div>

        </div>

        <%
                }
            } else {
        %>

            <p>No open queues available.</p>

        <%
            }
        %>

        <a href="${pageContext.request.contextPath}/admin/dashboard.jsp">
            Back to Dashboard
        </a>
    </div>

</body>
</html>
