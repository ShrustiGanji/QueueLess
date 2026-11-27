
<%@ page import="java.util.List"%>
<%@ page import="com.queueless.model.Queue"%>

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
			<span>Admin Panel</span> <a class="logout-button"
				href="${pageContext.request.contextPath}/logout"> Logout </a>
		</div>
	</header>

	<div class="app-layout">

		<aside class="sidebar">
			<nav>
				<a class="sidebar-link"
					href="${pageContext.request.contextPath}/admin/dashboard">
					Dashboard </a> <a class="sidebar-link"
					href="${pageContext.request.contextPath}/admin/create-service.jsp">
					Create Service </a> <a class="sidebar-link"
					href="${pageContext.request.contextPath}/admin/create-queue.jsp">
					Create Queue </a> <a class="sidebar-link"
					href="${pageContext.request.contextPath}/admin/queue-management">
					Queue Management </a> <a class="sidebar-link active"
					href="${pageContext.request.contextPath}/admin/queue-history">
					Queue History </a>
			</nav>
		</aside>

		<main class="dashboard-content">

			<section class="dashboard-heading">
				<h1>Queue History</h1>
				<p>View previous queues and manage closed queues.</p>
				<%
				String message = (String) session.getAttribute("message");

				if (message != null) {
				%>
				<p class="status-message"><%=message%></p>
				<%
				session.removeAttribute("message");
				}
				%>
			</section>

			<%
			List<Queue> queues = (List<Queue>) request.getAttribute("queues");
			%>

			<section class="history-card">

				<h2>All Queues</h2>

				<%
				if (queues != null && !queues.isEmpty()) {
				%>

				<div class="history-table-wrapper">
					<table class="history-table">
						<thead>
							<tr>
								<th>Queue ID</th>
								<th>Service</th>
								<th>Queue Date</th>
								<th>Status</th>
								<th>Action</th>
							</tr>
						</thead>

						<tbody>
							<%
							for (Queue queue : queues) {
							%>
							<tr>
								<td>#<%=queue.getQueueId()%></td>

								<td><%=queue.getServiceName()%></td>

								<td><%=queue.getQueueDate()%></td>

								<td><span
									class="history-status
                                        <%=queue.getStatus().toLowerCase()%>">
										<%=queue.getStatus()%>
								</span></td>

								<td>
									<%
									boolean canReopen = "CLOSED".equals(queue.getStatus())
											&& queue.getQueueDate().toLocalDate().equals(java.time.LocalDate.now());
									%> <%
 if (canReopen) {
 %>
									<form
										action="${pageContext.request.contextPath}/admin/reopen-queue"
										method="post">
										<input type="hidden" name="queueId"
											value="<%=queue.getQueueId()%>">

										<button type="submit" class="reopen-button">Reopen
											Queue</button>
									</form> <%
 } else {
 %> <%
 }
 %>
								</td>
							</tr>
							<%
							}
							%>
						</tbody>
					</table>
				</div>

				<%
				} else {
				%>

				<div class="empty-queue-card">
					<h3>No Queue History</h3>
					<p>No queues are available to display.</p>
				</div>

				<%
				}
				%>

			</section>

			<div class="queue-page-links">
				<a href="${pageContext.request.contextPath}/admin/dashboard">
					Back to Dashboard </a>
			</div>

		</main>
	</div>

</body>
</html>
