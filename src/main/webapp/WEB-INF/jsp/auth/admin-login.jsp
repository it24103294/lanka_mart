<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:include page="../fragments/header.jsp" />

<div class="content-box" style="max-width:420px;margin:40px auto;">
    <h2>Admin Login</h2>
    <c:if test="${not empty error}">
        <div class="alert">${error}</div>
    </c:if>
    <form method="post" action="<c:url value='/auth/admin-login'/>">
        <div class="form-group">
            <label>Username</label>
            <input type="text" name="username" required />
        </div>
        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password" required />
        </div>
        <button class="btn" type="submit">Login</button>
    </form>
</div>

<jsp:include page="../fragments/footer.jsp" />


