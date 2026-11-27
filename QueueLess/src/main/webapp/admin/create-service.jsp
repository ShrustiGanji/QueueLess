
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>QueueLess - Create Service</title>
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

                <a class="sidebar-link active"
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
                <h1>Create Service</h1>
                <p>Add a new service to QueueLess.</p>
            </section>

            <section class="create-service-card">
                <h2>Service Details</h2>
                <p class="form-description">
                    Enter the service name and description below.
                </p>

                <form
                    action="${pageContext.request.contextPath}/admin/create-service"
                    method="post"
                    class="service-form">

                    <div class="form-group">
                        <label for="serviceName">Service Name</label>
                        <input
                            type="text"
                            id="serviceName"
                            name="serviceName"
                            placeholder="Enter service name"
                            required>
                    </div>

                    <div class="form-group">
                        <label for="description">Description</label>
                        <textarea
                            id="description"
                            name="description"
                            rows="5"
                            placeholder="Describe the service"
                            required></textarea>
                    </div>

                    <button type="submit" class="primary-button">
                        Create Service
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
