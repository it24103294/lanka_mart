<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:include page="../fragments/header.jsp" />

<div class="content-box" style="padding:20px; background:#f9f9f9; border:1px solid #ddd; border-radius:8px; margin:20px auto; max-width:1000px; font-family:Arial, sans-serif;">
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:20px;">
        <h2 style="margin:0; color:#333;">Admins</h2>
        <a class="btn" href="<c:url value='/admin/admins/add' />"
           style="padding:8px 16px; background:#007bff; color:white; text-decoration:none; border-radius:5px; font-size:14px;">
            Add Admin
        </a>
    </div>

    <c:if test="${empty admins}">
        <div style="padding:10px; background:#fff3cd; border:1px solid #ffeeba; border-radius:5px; color:#856404;">
            No admins yet.
            <a href="<c:url value='/admin/admins/add' />" style="color:#007bff; text-decoration:none; font-weight:bold;">
                Create the first admin
            </a>.
        </div>
    </c:if>

    <table style="width:100%; border-collapse:collapse; margin-top:15px; background:white; box-shadow:0 2px 6px rgba(0,0,0,0.1);">
        <thead>
        <tr style="background:#007bff; color:white; text-align:left;">
            <th style="padding:10px; border:1px solid #ddd;">#</th>
            <th style="padding:10px; border:1px solid #ddd;">ID</th>
            <th style="padding:10px; border:1px solid #ddd;">Username</th>
            <th style="padding:10px; border:1px solid #ddd;">Email</th>
            <th style="padding:10px; border:1px solid #ddd;">Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="admin" items="${admins}" varStatus="status">
            <tr style="border-bottom:1px solid #ddd;">
                <td style="padding:10px; text-align:center;">${status.index + 1}</td>
                <td style="padding:10px;">${admin.id}</td>
                <td style="padding:10px;">${admin.username}</td>
                <td style="padding:10px;">${admin.email}</td>
                <td style="padding:10px;">
                    <a href="<c:url value='/admin/admins/edit/${admin.id}'/>"
                       style="color:#28a745; text-decoration:none; margin-right:8px;">Edit</a>
                    |
                    <a href="<c:url value='/admin/admins/delete/${admin.id}'/>"
                       style="color:#dc3545; text-decoration:none; margin-left:8px;">Delete</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<jsp:include page="../fragments/footer.jsp" />
