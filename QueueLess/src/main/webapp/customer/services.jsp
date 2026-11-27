
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.queueless.model.Service" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Services</title>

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

                <a class="sidebar-link active"
                   href="${pageContext.request.contextPath}/customer/services">
                    Services
                </a>

                <a class="sidebar-link"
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
                <h1>Available Services</h1>
                <p>Select a service to join its queue.</p>
            </section>

            <section class="service-grid">

                <%
                    List<Service> services =
                        (List<Service>) request.getAttribute("services");

                    Map<Integer, Integer> openQueues =
                        (Map<Integer, Integer>) request.getAttribute("openQueues");

                    if (services != null && !services.isEmpty()) {

                        for (Service service : services) {

                            Integer queueId = null;

                            if (openQueues != null) {
                                queueId = openQueues.get(service.getServiceId());
                            }
                %>

                <div class="service-card">

                    <div class="service-icon">S</div>

                    <h2>
                        <%= service.getServiceName() %>
                    </h2>

                    <p class="service-description">
                        <%= service.getDescription() != null
                            ? service.getDescription()
                            : "" %>
                    </p>

                    <div class="service-status">
                        <span class="status-dot"></span>
                        <%= service.getStatus() %>
                    </div>

                    <% if (queueId != null && queueId > 0) { %>

                        <form
                            action="${pageContext.request.contextPath}/customer/join-queue"
                            method="post">

                            <input type="hidden"
                                   name="queueId"
                                   value="<%= queueId %>">

                            <button type="submit"
                                    class="primary-button">
                                Join Queue
                            </button>

                        </form>

                    <% } else { %>

                        <p class="queue-unavailable">
                            No open queue currently available.
                        </p>

                    <% } %>

                </div>

                <%
                        }

                    } else {
                %>

                    <div class="empty-services">

                        <div class="empty-icon">S</div>

                        <h2>No services available</h2>

                        <p>
                            There are currently no active services available.
                        </p>

                    </div>

                <%
                    }
                %>

            </section>

        </main>

    </div>

</body>
</html>
