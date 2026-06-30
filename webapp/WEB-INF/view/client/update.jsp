<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Email To Task Converter</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Custom CSS -->
    <link rel="stylesheet" href="<c:url value='/resources/client/css/style.css' />">

    <!-- Favicon   -->
    <link rel="icon" type="image/png" href="https://ssl.gstatic.com/ui/v1/icons/mail/rfr/gmail.ico">

    <%-- Fontawesome  --%>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">


</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">Email To Task Converter</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a href="/" class="nav-link">Trang chủ</a></li>
                <li class="nav-item">
                    <c:if test="${not empty pageContext.request.userPrincipal}">
                        <form action="/logout" method="post">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                            <button type="submit" class="nav-link">Đăng xuất</button>
                        </form>
                    </c:if>
                    <c:if test="${empty pageContext.request.userPrincipal}">
                        <a href="/login" class="nav-link">Đăng nhập</a>
                    </c:if>
                </li>
            </ul>
        </div>
    </div>
</nav>

<!-- Main Content -->
<div class="container">
    <div class="update-form">
        <h4 class="text-center mb-4">
            <i class="fa-solid fa-pen-to-square me-2"></i>Cập nhật trạng thái công việc
        </h4>

        <form:form action="/edit" method="post" modelAttribute="update">
            <form:hidden path="gmailId"/>

            <div class="mb-3">
                <label class="form-label">Trạng thái</label>
                <form:select path="status" cssClass="form-select">
                    <form:option value="Pending">Pending</form:option>
                    <form:option value="Done">Done</form:option>
                </form:select>
            </div>

            <div class="d-grid">
                <button type="submit" class="btn btn-warning">
                    <i class="fa-solid fa-rotate me-1"></i> Cập nhật
                </button>
            </div>
        </form:form>
    </div>
</div>


<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<!-- Custom JS -->
<script src="<c:url value='/resources/client/js/main.js' />"></script>

</body>
</html>
