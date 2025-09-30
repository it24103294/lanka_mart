<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:include page="../fragments/header.jsp" />

<div class="content-box">
    <div class="page-header">
        <h2>User Management</h2>
        <a href="<c:url value='/admin/users/add'/>" class="btn">Add New User</a>
    </div>
    <table class="styled-table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Username</th>
            <th>Email</th>
            <th>Role</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="user" items="${users}">
            <tr>
                <td>${user.id}</td>
                <td>${user.username}</td>
                <td>${user.email}</td>
                <td>${user.role}</td>
                <td class="actions">
                    <a href="<c:url value='/admin/users/edit/${user.id}'/>">Edit</a>
                    <a href="<c:url value='/admin/users/delete/${user.id}'/>" onclick="return confirm('Are you sure?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<jsp:include page="../fragments/footer.jsp" />
