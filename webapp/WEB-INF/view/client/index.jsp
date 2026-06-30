<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
<div class="container mt-5">
    <div class="text-center mb-4">
        <h1 class="fw-bold text-primary">Chào mừng đến Email To Task Converter</h1>
        <p class="lead text-muted">Công cụ giúp bạn tự động tạo Task từ Email quan trọng.</p>
        <div class="content">
            <table class="table table-hover">
                <tr>
                    <th>#</th>
                    <th>Tiêu đề</th>
                    <th>Người gửi</th>
                    <th>Ngày nhận</th>
                    <th>Trạng thái</th>
                    <th>Hành động</th>
                </tr>
                <c:forEach var="task" varStatus="loop" items="${tasks}">
                    <tr>
                        <td>${loop.index + 1}</td>
                        <td>${task.title}</td>
                        <td>${task.sender}</td>
                        <td>${task.receivedDate}</td>
                        <td>${task.status}</td>
                        <td style="display: flex; justify-content: center;">
                            <a href="/edit-page/${task.gmailId}" style="padding: 2px"><i class="fa-solid fa-pen-to-square text-warning"></i></a>
                            <form action="/delete/${task.gmailId}" method="post">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                <button type="submit" style="border: none" onclick="return confirm('Xóa task này?')">
                                    <i class="fa-solid fa-trash text-danger"></i>
                                </button>
                            </form>

                        </td>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </div>

    <div id="taskList" class="row justify-content-center mt-4">
        <!-- Task cards sẽ được hiển thị ở đây -->
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<!-- Custom JS -->
<script src="<c:url value='/resources/client/js/main.js' />"></script>

</body>
</html>
