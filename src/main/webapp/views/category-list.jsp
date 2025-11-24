<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Category</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">

    <style>
        .navbar-brand {
            font-weight: bold;
        }
        .table-actions {
            white-space: nowrap;
        }
        .role-badge {
            font-size: 0.85rem;
        }
    </style>
</head>
<body>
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
                    <span class="badge bg-success role-badge me-2">USER</span>
                </c:when>
                <c:when test="${currentUser.roleId == 2}">
                    <span class="badge bg-warning role-badge me-2">MANAGER</span>
                </c:when>
                <c:when test="${currentUser.roleId == 3}">
                    <span class="badge bg-danger role-badge me-2">ADMIN</span>
                </c:when>
            </c:choose>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-light btn-sm">
                <i class="bi bi-box-arrow-right"></i> Đăng xuất
            </a>
        </div>
    </div>
</nav>

<div class="container mt-4">
    <!-- Header -->
    <div class="row mb-4">
        <div class="col">
            <h2>
                <i class="bi bi-list-ul"></i>
                Danh sách Category
                <c:if test="${currentUser.roleId == 2}">
                    <small class="text-muted">(Của bạn)</small>
                </c:if>
            </h2>
        </div>
        <div class="col text-end">
            <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addModal">
                <i class="bi bi-plus-circle"></i> Thêm Category
            </button>
        </div>
    </div>

    <!-- Alert Messages -->
    <c:if test="${not empty param.success}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            <i class="bi bi-check-circle"></i> ${param.success}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            <i class="bi bi-exclamation-triangle"></i> ${param.error}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <!-- Table -->
    <div class="card shadow-sm">
        <div class="card-body">
            <c:choose>
                <c:when test="${empty categories}">
                    <div class="text-center py-5">
                        <i class="bi bi-inbox" style="font-size: 4rem; color: #ccc;"></i>
                        <p class="text-muted mt-3">Chưa có category nào</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead class="table-light">
                            <tr>
                                <th style="width: 5%;">ID</th>
                                <th style="width: 40%;">Tên Category</th>
                                <th style="width: 25%;">Người tạo</th>
                                <th style="width: 15%;">Role</th>
                                <th style="width: 15%;" class="text-center">Thao tác</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${categories}" var="cat">
                                <tr>
                                    <td>${cat.id}</td>
                                    <td>
                                        <strong>${cat.name}</strong>
                                    </td>
                                    <td>
                                        <i class="bi bi-person"></i> ${cat.user.name}
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${cat.user.roleId == 1}">
                                                <span class="badge bg-success">User</span>
                                            </c:when>
                                            <c:when test="${cat.user.roleId == 2}">
                                                <span class="badge bg-warning text-dark">Manager</span>
                                            </c:when>
                                            <c:when test="${cat.user.roleId == 3}">
                                                <span class="badge bg-danger">Admin</span>
                                            </c:when>
                                        </c:choose>
                                    </td>
                                    <td class="text-center table-actions">
                                        <!-- View Button -->
                                        <a href="${pageContext.request.contextPath}${originalServletPath}?action=view&id=${cat.id}"
                                           class="btn btn-sm btn-info text-white"
                                           title="Xem chi tiết">
                                            <i class="bi bi-eye"></i>
                                        </a>

                                        <!-- Edit Button (chỉ hiện nếu có quyền) -->
                                        <c:if test="${currentUser.roleId == 3 || cat.user.id == currentUser.id}">
                                            <button class="btn btn-sm btn-warning"
                                                    onclick="openEditModal(${cat.id}, '${cat.name}')"
                                                    title="Chỉnh sửa">
                                                <i class="bi bi-pencil"></i>
                                            </button>

                                            <!-- Delete Button -->
                                            <button class="btn btn-sm btn-danger"
                                                    onclick="confirmDelete(${cat.id}, '${cat.name}')"
                                                    title="Xóa">
                                                <i class="bi bi-trash"></i>
                                            </button>
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

<!-- Add Modal -->
<div class="modal fade" id="addModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <c:out value="${originalServletPath}" default="NULL"/>
            <form action="${pageContext.request.contextPath}${originalServletPath}" method="post">
                <input type="hidden" name="action" value="add">
                <div class="modal-header bg-primary text-white">
                    <h5 class="modal-title">
                        <i class="bi bi-plus-circle"></i> Thêm Category Mới
                    </h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="addName" class="form-label">Tên Category <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="addName" name="name" required
                               placeholder="Nhập tên category...">
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-save"></i> Lưu
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Edit Modal -->
<div class="modal fade" id="editModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="${pageContext.request.contextPath}${originalServletPath}" method="post">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="id" id="editId">
                <div class="modal-header bg-warning">
                    <h5 class="modal-title">
                        <i class="bi bi-pencil"></i> Chỉnh sửa Category
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="editName" class="form-label">Tên Category <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="editName" name="name" required>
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
<form id="deleteForm" action="${pageContext.request.contextPath}${originalServletPath}" method="post" style="display: none;">
    <input type="hidden" name="action" value="delete">
    <input type="hidden" name="id" id="deleteId">
</form>

<!-- Bootstrap 5 JS Bundle -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script>
    // Open Edit Modal
    function openEditModal(id, name) {
        document.getElementById('editId').value = id;
        document.getElementById('editName').value = name;
        new bootstrap.Modal(document.getElementById('editModal')).show();
    }

    // Confirm Delete
    function confirmDelete(id, name) {
        if (confirm('Bạn có chắc chắn muốn xóa category "' + name + '" không?')) {
            document.getElementById('deleteId').value = id;
            document.getElementById('deleteForm').submit();
        }
    }

    // Auto hide alerts after 5 seconds
    setTimeout(function() {
        const alerts = document.querySelectorAll('.alert');
        alerts.forEach(alert => {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        });
    }, 5000);
</script>
</body>
</html>