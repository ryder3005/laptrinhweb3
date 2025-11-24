<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chi tiết Category - ${category.name}</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">

    <style>
        .detail-card {
            border-left: 4px solid #0d6efd;
        }
        .info-label {
            font-weight: 600;
            color: #6c757d;
        }
        .info-value {
            font-size: 1.1rem;
        }
    </style>
</head>
<body class="bg-light">
<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">
            <i class="bi bi-folder2-open"></i> Category Manager
        </a>
        <div class="ms-auto d-flex align-items-center text-white">
                <span class="me-3">
                    <i class="bi bi-person-circle"></i> ${currentUser.name}
                </span>
            <c:choose>
                <c:when test="${currentUser.roleId == 1}">
                    <span class="badge bg-success me-2">USER</span>
                </c:when>
                <c:when test="${currentUser.roleId == 2}">
                    <span class="badge bg-warning me-2">MANAGER</span>
                </c:when>
                <c:when test="${currentUser.roleId == 3}">
                    <span class="badge bg-danger me-2">ADMIN</span>
                </c:when>
            </c:choose>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <!-- Breadcrumb -->
    <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
            <li class="breadcrumb-item">
                <a href="${pageContext.request.contextPath}${pageContext.request.servletPath}">
                    <i class="bi bi-house"></i> Trang chủ
                </a>
            </li>
            <li class="breadcrumb-item active" aria-current="page">Chi tiết Category</li>
        </ol>
    </nav>

    <!-- Detail Card -->
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="card shadow detail-card">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">
                        <i class="bi bi-info-circle"></i> Thông tin Category
                    </h4>
                </div>
                <div class="card-body p-4">
                    <div class="row mb-3">
                        <div class="col-md-3 info-label">ID:</div>
                        <div class="col-md-9 info-value">
                            <span class="badge bg-secondary">#${category.id}</span>
                        </div>
                    </div>

                    <hr>

                    <div class="row mb-3">
                        <div class="col-md-3 info-label">Tên Category:</div>
                        <div class="col-md-9 info-value">
                            <strong>${category.name}</strong>
                        </div>
                    </div>

                    <hr>

                    <div class="row mb-3">
                        <div class="col-md-3 info-label">Người tạo:</div>
                        <div class="col-md-9 info-value">
                            <i class="bi bi-person-circle text-primary"></i> ${category.user.username}
                        </div>
                    </div>

                    <hr>

                    <div class="row mb-3">
                        <div class="col-md-3 info-label">Email:</div>
                        <div class="col-md-9 info-value">
                            <c:choose>
                                <c:when test="${not empty category.user.email}">
                                    <i class="bi bi-envelope"></i> ${category.user.email}
                                </c:when>
                                <c:otherwise>
                                    <span class="text-muted">Chưa cập nhật</span>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>

                    <hr>

                    <div class="row mb-3">
                        <div class="col-md-3 info-label">Quyền:</div>
                        <div class="col-md-9 info-value">
                            <c:choose>
                                <c:when test="${category.user.roleId == 1}">
                                        <span class="badge bg-success">
                                            <i class="bi bi-person"></i> User
                                        </span>
                                </c:when>
                                <c:when test="${category.user.roleId == 2}">
                                        <span class="badge bg-warning text-dark">
                                            <i class="bi bi-person-badge"></i> Manager
                                        </span>
                                </c:when>
                                <c:when test="${category.user.roleId == 3}">
                                        <span class="badge bg-danger">
                                            <i class="bi bi-shield-check"></i> Admin
                                        </span>
                                </c:when>
                            </c:choose>
                        </div>
                    </div>

                    <c:if test="${not empty category.createdAt}">
                        <hr>
                        <div class="row mb-3">
                            <div class="col-md-3 info-label">Ngày tạo:</div>
                            <div class="col-md-9 info-value">
                                <i class="bi bi-calendar-event"></i>
                                <fmt:formatDate value="${category.createdAt}" pattern="dd/MM/yyyy HH:mm:ss"/>
                            </div>
                        </div>
                    </c:if>

                    <c:if test="${not empty category.updatedAt}">
                        <hr>
                        <div class="row mb-3">
                            <div class="col-md-3 info-label">Cập nhật:</div>
                            <div class="col-md-9 info-value">
                                <i class="bi bi-clock-history"></i>
                                <fmt:formatDate value="${category.updatedAt}" pattern="dd/MM/yyyy HH:mm:ss"/>
                            </div>
                        </div>
                    </c:if>
                </div>

                <!-- Action Buttons -->
                <div class="card-footer bg-light">
                    <div class="d-flex justify-content-between">
                        <a href="${pageContext.request.contextPath}${pageContext.request.servletPath}"
                           class="btn btn-secondary">
                            <i class="bi bi-arrow-left"></i> Quay lại
                        </a>

                        <!-- Edit/Delete buttons nếu có quyền -->
                        <c:if test="${currentUser.roleId == 3 || category.user.id == currentUser.id}">
                            <div>
                                <button class="btn btn-warning me-2"
                                        data-bs-toggle="modal"
                                        data-bs-target="#editModal">
                                    <i class="bi bi-pencil"></i> Chỉnh sửa
                                </button>
                                <button class="btn btn-danger"
                                        onclick="confirmDelete()">
                                    <i class="bi bi-trash"></i> Xóa
                                </button>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Edit Modal -->
<div class="modal fade" id="editModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="${pageContext.request.contextPath}${pageContext.request.servletPath}" method="post">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="id" value="${category.id}">
                <div class="modal-header bg-warning">
                    <h5 class="modal-title">
                        <i class="bi bi-pencil"></i> Chỉnh sửa Category
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="editName" class="form-label">Tên Category <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="editName" name="name"
                               value="${category.name}" required>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                    <button type="submit" class="btn btn-warning">
                        <i class="bi bi-save"></i> Cập nhật
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Delete Form (Hidden) -->
<form id="deleteForm" action="${pageContext.request.contextPath}${pageContext.request.servletPath}" method="post" style="display: none;">
    <input type="hidden" name="action" value="delete">
    <input type="hidden" name="id" value="${category.id}">
</form>

<!-- Bootstrap 5 JS Bundle -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script>
    function confirmDelete() {
        if (confirm('Bạn có chắc chắn muốn xóa category "${category.name}" không?')) {
            document.getElementById('deleteForm').submit();
        }
    }
</script>
</body>
</html>