
<%@ page import="com.queueless.model.QueueEntry" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - My Queue</title>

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

                <a class="sidebar-link active"
                   href="${pageContext.request.contextPath}/customer/queue-status">
                    My Queues
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/customer/queue-history">
                    History
                </a>
            </nav>
        </aside>

        <main class="dashboard-content">

            <section class="dashboard-heading">
                <h1>My Queue Status</h1>
                <p>View your current queue details and status.</p>
            </section>

            <!-- Join queue success/error message -->

            <%
                String queueMessage =
                    (String) request.getAttribute("queueMessage");

                String queueMessageType =
                    (String) request.getAttribute("queueMessageType");

                Integer joinedToken =
                    (Integer) request.getAttribute("joinedToken");

                if (queueMessage != null) {
            %>

                <div class="<%= "success".equals(queueMessageType)
                                ? "success-message"
                                : "error-message" %>">

                    <%= queueMessage %>

                    <% if (joinedToken != null) { %>
                        <br>
                        Your token number is:
                        <strong><%= joinedToken %></strong>
                    <% } %>

                </div>

            <%
                }
            %>

            <!-- Existing cancellation message -->

            <%
                String message =
                    (String) session.getAttribute("message");

                String error =
                    (String) session.getAttribute("error");

                if (message != null) {
            %>

                <p class="status-message">
                    <%= message %>
                </p>

            <%
                    session.removeAttribute("message");
                }

                if (error != null) {
            %>

                <p class="status-message">
                    <%= error %>
                </p>

            <%
                    session.removeAttribute("error");
                }
            %>

            <%
                QueueEntry entry =
                    (QueueEntry) request.getAttribute("queueEntry");

                if (entry != null) {

                    Integer position =
                        (Integer) request.getAttribute("queuePosition");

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

                <section class="queue-status-card">

                    <div class="queue-card-header">

                        <div>
                            <h2>Your Queue</h2>

                            <p>
                                Queue ID: <%= entry.getQueueId() %>
                            </p>
                        </div>

                        <span class="queue-status-badge <%= statusClass %>">
                            <%= status %>
                        </span>

                    </div>

                    <div class="token-section">

                        <p class="token-label">
                            Your Token Number
                        </p>

                        <h1 class="token-number">
                            <%= entry.getTokenNumber() %>
                        </h1>

                    </div>

                    <div class="queue-details">

                        <div class="queue-detail">

                            <span class="detail-label">
                                Your Position
                            </span>

                            <strong>
                                <%
                                    if (position != null && position > 0) {
                                %>

                                    <%= position %>

                                <%
                                    } else {
                                %>

                                    &mdash;

                                <%
                                    }
                                %>
                            </strong>

                        </div>

                        <div class="queue-detail">

                            <span class="detail-label">
                                Joined At
                            </span>

                            <strong>
                                <%= entry.getJoinedAt() %>
                            </strong>

                        </div>

                        <div class="queue-detail">

                            <span class="detail-label">
                                Queue ID
                            </span>

                            <strong>
                                <%= entry.getQueueId() %>
                            </strong>

                        </div>

                    </div>

                    <% if ("WAITING".equals(status)) { %>

                        <form
                            class="cancel-queue-form"
                            action="${pageContext.request.contextPath}/customer/cancel-queue"
                            method="post"
                            onsubmit="return confirm('Are you sure you want to cancel your queue?');">

                            <input
                                type="hidden"
                                name="entryId"
                                value="<%= entry.getEntryId() %>">

                            <button
                                type="submit"
                                class="danger-button">
                                Cancel Queue
                            </button>

                        </form>

                    <% } %>

                </section>

            <%
                } else {
            %>

                <section class="empty-queue-card">

                    <div class="empty-queue-icon">Q</div>

                    <h2>No Active Queue</h2>

                    <p>
                        You are not currently in any queue.
                    </p>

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
