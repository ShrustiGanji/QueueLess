
<%@ page import="java.util.List" %>
<%@ page import="com.queueless.model.QueueEntry" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Queue History</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css?v=20261118">
</head>

<body class="dashboard-page">

    <header class="app-header">
        <div class="app-brand">QueueLess</div>
        <div class="header-right">
            <span>Welcome!</span>
            <a class="logout-button"
               href="${pageContext.request.contextPath}/logout">
                Logout
            </a>
        </div>
    </header>

    <div class="app-layout">

        <aside class="sidebar">
            <nav>
                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/customer/dashboard.jsp">
                    Dashboard
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/customer/services">
                    Services
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/customer/queue-status">
                    My Queues
                </a>

                <a class="sidebar-link active"
                   href="${pageContext.request.contextPath}/customer/queue-history">
                    History
                </a>
            </nav>
        </aside>

        <main class="dashboard-content">

            <section class="dashboard-heading">
                <h1>My Queue History</h1>
                <p>View your previous queues and their statuses.</p>
            </section>

            <%
                List<QueueEntry> history =
                    (List<QueueEntry>) request.getAttribute("history");

                if (history != null && !history.isEmpty()) {
            %>

            <section class="container" style="margin-top: 28px;">

                <h2>Previous Queues</h2>

                <table>
                    <thead>
                        <tr>
                            <th>Token Number</th>
                            <th>Queue ID</th>
                            <th>Status</th>
                            <th>Joined At</th>
                        </tr>
                    </thead>

                    <tbody>
                        <%
                            for (QueueEntry entry : history) {
                                String status = entry.getStatus();
                                String statusClass = "status-default";

                                if ("WAITING".equals(status)) {
                                    statusClass = "status-waiting";
                                } else if ("CALLED".equals(status)) {
                                    statusClass = "status-called";
                                } else if ("SERVED".equals(status)) {
                                    statusClass = "status-served";
                                } else if ("CANCELLED".equals(status)) {
                                    statusClass = "status-cancelled";
                                }
                        %>

                        <tr>
                            <td><%= entry.getTokenNumber() %></td>
                            <td><%= entry.getQueueId() %></td>
                            <td>
                                <span class="queue-status-badge <%= statusClass %>">
                                    <%= status %>
                                </span>
                            </td>
                            <td><%= entry.getJoinedAt() %></td>
                        </tr>

                        <%
                            }
                        %>
                    </tbody>
                </table>

            </section>

            <%
                } else {
            %>

            <section class="empty-queue-card">
                <div class="empty-queue-icon">H</div>
                <h2>No Queue History</h2>
                <p>You haven't joined any queues yet.</p>

                <a class="primary-button"
                   href="${pageContext.request.contextPath}/customer/services">
                    Browse Services
                </a>
            </section>

            <%
                }
            %>

            <div class="queue-page-links">
                <a href="${pageContext.request.contextPath}/customer/services">
                    View Services
                </a>

                <a href="${pageContext.request.contextPath}/customer/dashboard.jsp">
                    Back to Dashboard
                </a>
            </div>

        </main>
    </div>

</body>
</html>
