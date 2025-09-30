<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<jsp:include page="../fragments/header.jsp" />

<div class="content-box">
    <div class="page-header">
        <h2><c:if test="${user.id == null}">Add New</c:if><c:if test="${user.id != null}">Edit</c:if> User</h2>
    </div>
    <c:choose>
        <c:when test='${user.id == null}'>
            <c:url var="formAction" value="/admin/users/add" />
        </c:when>
        <c:otherwise>
            <c:url var="formAction" value="/admin/users/edit" />
        </c:otherwise>
    </c:choose>
    <form:form modelAttribute="user" action="${formAction}" method="post" class="styled-form">
        <form:hidden path="id"/>
        <div class="input-group">
            <form:label path="username">Username:</form:label>
            <form:input path="username"/>
        </div>
        <div class="input-group">
            <form:label path="email">Email:</form:label>
            <form:input path="email" type="email"/>
        </div>
        <div class="input-group">
            <form:label path="password">Password: <c:if test="${user.id != null}">(Leave blank to keep current)</c:if></form:label>
            <form:password path="password"/>
        </div>
        <div class="input-group">
            <form:label path="role">Role:</form:label>
            <form:input path="role"/>
        </div>
        <button type="submit" class="btn">Save User</button>
    </form:form>
</div>

<jsp:include page="../fragments/footer.jsp" />
