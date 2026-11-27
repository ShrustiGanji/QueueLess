
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Customer Dashboard</title>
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
                <a class="sidebar-link active"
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

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/customer/queue-history">
                    History
                </a>
            </nav>
        </aside>

        <main class="dashboard-content">

            <section class="dashboard-heading">
                <h1>Dashboard</h1>
                <p>Welcome to QueueLess! Choose a service to join a queue.</p>
            </section>

            <section class="dashboard-cards">

                <a class="dashboard-card"
                   href="${pageContext.request.contextPath}/customer/queue-status">
                    <div class="stat-icon blue-icon">Q</div>
                    <div>
                        <h2>My Queues</h2>
                        <p>View your queue status</p>
                    </div>
                </a>

                <a class="dashboard-card"
                   href="${pageContext.request.contextPath}/customer/services">
                    <div class="stat-icon green-icon">S</div>
                    <div>
                        <h2>Available Services</h2>
                        <p>Explore and join a queue</p>
                    </div>
                </a>

                <a class="dashboard-card"
                   href="${pageContext.request.contextPath}/customer/queue-history">
                    <div class="stat-icon purple-icon">H</div>
                    <div>
                        <h2>Queue History</h2>
                        <p>View your previous queues</p>
                    </div>
                </a>

            </section>

            <section class="dashboard-section">
                <div class="section-heading">
                    <div>
                        <h2>Get Started</h2>
                        <p>Manage your queues and access services.</p>
                    </div>
                </div>

                <div class="quick-actions">

                    <div class="action-card">
                        <div class="action-icon">01</div>
                        <h3>Browse Services</h3>
                        <p>Find the service you need and join its queue.</p>
                        <a class="primary-button"
                           href="${pageContext.request.contextPath}/customer/services">
                            View Services
                        </a>
                    </div>

                    <div class="action-card">
                        <div class="action-icon">02</div>
                        <h3>Track Your Queue</h3>
                        <p>Check the status of the queues you've joined.</p>
                        <a class="primary-button"
                           href="${pageContext.request.contextPath}/customer/queue-status">
                            My Queues
                        </a>
                    </div>

                    <div class="action-card">
                        <div class="action-icon">03</div>
                        <h3>View History</h3>
                        <p>Review your previous queue entries.</p>
                        <a class="primary-button"
                           href="${pageContext.request.contextPath}/customer/queue-history">
                            View History
                        </a>
                    </div>

                </div>
            </section>

        </main>
    </div>

</body>
</html>
