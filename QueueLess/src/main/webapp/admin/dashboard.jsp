
<%@ page import="com.queueless.model.DashboardStats" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Admin Dashboard</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css?v=20261118">
</head>

<body class="dashboard-page">

    <header class="app-header">
        <div class="app-brand">QueueLess</div>
        <div class="header-right">
            <span>Admin Panel</span>
            <a class="logout-button"
               href="${pageContext.request.contextPath}/logout">
                Logout
            </a>
        </div>
    </header>

    <div class="app-layout">

        <aside class="sidebar">
            <nav>
                <a class="sidebar-link active"
                   href="${pageContext.request.contextPath}/admin/dashboard">
                    Dashboard
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/admin/create-service.jsp">
                    Create Service
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/admin/create-queue.jsp">
                    Create Queue
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/admin/queue-management">
                    Queue Management
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/admin/queue-history">
                    Queue History
                </a>
            </nav>
        </aside>

        <main class="dashboard-content">

            <section class="dashboard-heading">
                <h1>Admin Dashboard</h1>
                <p>Monitor services, queues, and customer activity.</p>
            </section>

            <%
                DashboardStats stats =
                    (DashboardStats) request.getAttribute("stats");
            %>

            <% if (stats != null) { %>

            <section class="stats-section">
                <h2>Dashboard Statistics</h2>

                <div class="stats-grid">

                    <div class="stat-card">
                        <span class="stat-label">Total Services</span>
                        <h2 class="stat-value">
                            <%= stats.getTotalServices() %>
                        </h2>
                    </div>

                    <div class="stat-card">
                        <span class="stat-label">Active Services</span>
                        <h2 class="stat-value">
                            <%= stats.getActiveServices() %>
                        </h2>
                    </div>

                    <div class="stat-card">
                        <span class="stat-label">Open Queues</span>
                        <h2 class="stat-value">
                            <%= stats.getOpenQueues() %>
                        </h2>
                    </div>

                    <div class="stat-card">
                        <span class="stat-label">Customers Waiting</span>
                        <h2 class="stat-value">
                            <%= stats.getCustomersWaiting() %>
                        </h2>
                    </div>

                    <div class="stat-card">
                        <span class="stat-label">Customers Called</span>
                        <h2 class="stat-value">
                            <%= stats.getCustomersCalled() %>
                        </h2>
                    </div>

                    <div class="stat-card">
                        <span class="stat-label">Customers Served Today</span>
                        <h2 class="stat-value">
                            <%= stats.getCustomersServedToday() %>
                        </h2>
                    </div>

                    <div class="stat-card">
                        <span class="stat-label">Customers Cancelled Today</span>
                        <h2 class="stat-value">
                            <%= stats.getCustomersCancelledToday() %>
                        </h2>
                    </div>

                </div>
            </section>

            <% } else { %>

            <section class="empty-queue-card">
                <h2>Statistics Unavailable</h2>
                <p>Dashboard statistics could not be loaded.</p>
            </section>

            <% } %>

            <section class="admin-actions-section">
                <h2>Management</h2>
                <p>Manage your services and queues from here.</p>

                <div class="admin-actions-grid">

                    <a class="admin-action-card"
                       href="${pageContext.request.contextPath}/admin/create-service.jsp">
                        <h3>Create Service</h3>
                        <p>Add a new service to QueueLess.</p>
                      
                    </a>

                    <a class="admin-action-card"
                       href="${pageContext.request.contextPath}/admin/create-queue.jsp">
                        <h3>Create Queue</h3>
                        <p>Open a queue for a service.</p>
                       
                    </a>

                    <a class="admin-action-card"
                       href="${pageContext.request.contextPath}/admin/queue-management">
                        <h3>Queue Management</h3>
                        <p>Call customers and manage active queues.</p>
                        
                    </a>

                    <a class="admin-action-card"
                       href="${pageContext.request.contextPath}/admin/queue-history">
                        <h3>Queue History</h3>
                        <p>Review previous queues and their statuses.</p>
                       
                    </a>

                </div>
            </section>

        </main>
    </div>

</body>
</html>
