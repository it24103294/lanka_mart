<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:include page="fragments/header.jsp" />

<div class="content-box" style="text-align: center; padding: 60px 20px;">
    <h1 style="font-size: 2.5em; color: var(--text-color);">Welcome to LankaMart</h1>
    <p style="font-size: 1.2em; color: var(--subtle-text); max-width: 600px; margin: 20px auto 30px auto;">
        Discover a wide range of high-quality products. Your one-stop shop for everything you need.
    </p>
    <div>
        <a href="<c:url value='/products'/>" class="btn" style="padding: 15px 30px; font-size: 1.1em;">
            Browse All Products
        </a>
    </div>
</div>

<jsp:include page="fragments/footer.jsp" />
