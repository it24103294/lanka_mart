<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>LankaMart</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<header>
    <a href="<c:url value='/'/>" class="logo" aria-label="LankaMart Home">
        <span class="logo-mark" aria-hidden="true">
            <svg width="28" height="28" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path d="M3 4h2l1.6 8.2A2 2 0 0 0 8.6 14H18a2 2 0 0 0 2-1.6l1-5.4H6" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"/>
                <circle cx="9" cy="19" r="1.8" fill="currentColor"/>
                <circle cx="17" cy="19" r="1.8" fill="currentColor"/>
            </svg>
        </span>
        <span class="logo-text">LankaMart</span>
    </a>
    <nav>
        <a href="<c:url value='/products' />">Products</a>
        <c:choose>
            <c:when test="${sessionScope.role == 'ADMIN'}">
                <a href="<c:url value='/admin/users' />">Manage Users</a>
                <a href="<c:url value='/admin/products' />">Manage Products</a>
                <a href="<c:url value='/admin/admins' />">Manage Admins</a>
                <a href="<c:url value='/auth/logout' />">Logout</a>
            </c:when>
            <c:when test="${sessionScope.role == 'USER'}">
                <a href="<c:url value='/auth/logout' />">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="<c:url value='/auth/login' />">User Login</a>
                <a href="<c:url value='/auth/admin-login' />">Admin Login</a>
            </c:otherwise>
        </c:choose>
    </nav>
</header>
<main class="container">
    </main>
