<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:include page="../fragments/header.jsp" />

<div class="content-box" style="max-width:520px;margin:30px auto;">
    <h2><c:choose><c:when test="${empty admin.id}">Add</c:when><c:otherwise>Edit</c:otherwise></c:choose> Admin</h2>
    <c:choose>
        <c:when test='${empty admin.id}'>
            <c:url var="formAction" value="/admin/admins/add" />
        </c:when>
        <c:otherwise>
            <c:url var="formAction" value="/admin/admins/edit" />
        </c:otherwise>
    </c:choose>
    <form method="post" action="${formAction}">
        <c:if test="${not empty admin.id}">
            <input type="hidden" name="id" value="${admin.id}" />
        </c:if>
        <div class="form-group">
            <label>Username</label>
            <input type="text" name="username" value="${admin.username}" required />
        </div>
        <div class="form-group">
            <label>Email</label>
            <input type="email" name="email" value="${admin.email}" required />
        </div>
        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password" />
        </div>
        <button class="btn" type="submit">Save</button>
        <a class="btn" href="<c:url value='/admin/admins' />" style="background:#999;">Cancel</a>
    </form>
    <p style="color:var(--subtle-text);margin-top:10px;">Leave password empty to keep current password when editing.</p>
</div>

<jsp:include page="../fragments/footer.jsp" />


