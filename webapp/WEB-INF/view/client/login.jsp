<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - Email To Task Converter</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">


</head>
<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center" style="min-height:100vh;">
    <div class="card shadow-sm" style="width:420px;">
        <div class="card-body p-5 text-center">
            <div style="text-align: center"><span>Đăng Nhập với Google</span></div>
            <div class="mt-2">
                <c:if test="${param.logout != null}">
                    <div style="color: green">
                        Đăng xuất thành công
                    </div>
                </c:if>
                <div class="d-flex justify-content-center align-items-center my-3"
                     style="gap: 20px">
                    <a href="/oauth2/authorization/google" title="Đăng nhập với Google">
                        <img height="40" width="40"
                             src="${env}/client/images/provider/default-google.png" />
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
