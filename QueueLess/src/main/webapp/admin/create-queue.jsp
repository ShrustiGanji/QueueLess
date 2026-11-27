
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Create Queue</title>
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
                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/admin/dashboard">
                    Dashboard
                </a>

                <a class="sidebar-link"
                   href="${pageContext.request.contextPath}/admin/create-service.jsp">
                    Create Service
                </a>

                <a class="sidebar-link active"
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
                <h1>Create Queue</h1>
                <p>Open a queue for one of your services.</p>
            </section>

            <section class="create-service-card">
                <h2>Queue Details</h2>
                <p class="form-description">
                    Enter the service ID and select the queue date.
                </p>

                <form
                    action="${pageContext.request.contextPath}/admin/create-queue"
                    method="post"
                    class="service-form">

                    <div class="form-group">
                        <label for="serviceId">Service ID</label>
                        <input
                            type="number"
                            id="serviceId"
                            name="serviceId"
                            min="1"
                            placeholder="Enter service ID"
                            required>
                    </div>

                    <div class="form-group">
                        <label for="queueDate">Queue Date</label>
                        <input
                            type="date"
                            id="queueDate"
                            name="queueDate"
                            required>
                    </div>

                    <button type="submit" class="primary-button">
                        Create Queue
                    </button>
                </form>
            </section>

            <div class="queue-page-links">
                <a href="${pageContext.request.contextPath}/admin/dashboard">
                    Back to Dashboard
                </a>
            </div>

        </main>
    </div>

</body>
</html>
