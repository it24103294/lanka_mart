<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<jsp:include page="fragments/header.jsp" />

<div class="content-box">
    <div class="page-header">
        <h2>Our Products</h2>
    </div>
    <form action="<c:url value='/products' />" method="get" class="input-group">
        <input type="text" name="keyword" placeholder="Search for products..." value="${param.keyword}"/>
    </form>
    <br/>
    <div class="product-grid">
        <c:forEach var="product" items="${products}">
            <div class="product-card">
                <h3>${product.name}</h3>
                <p>${product.description}</p>
                <p class="price">Rs. ${product.price}</p>
            </div>
        </c:forEach>
    </div>
</div>

<jsp:include page="fragments/footer.jsp" />
