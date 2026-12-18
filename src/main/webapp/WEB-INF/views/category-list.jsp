<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Thể loại"/>
<c:set var="activeMenu" value="theloai"/>
<%@ include file="common/header.jspf" %>

<div class="page-head">
    <h1>Danh sách thể loại</h1>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/the-loai?action=new">+ Thêm thể loại</a>
</div>

<table class="table">
    <thead>
    <tr><th>ID</th><th>Tên thể loại</th><th>Mô tả</th><th>Thao tác</th></tr>
    </thead>
    <tbody>
    <c:forEach var="t" items="${categories}">
        <tr>
            <td>${t.id}</td>
            <td><c:out value="${t.ten}"/></td>
            <td><c:out value="${t.moTa}"/></td>
            <td class="actions">
                <a class="btn btn-sm" href="${pageContext.request.contextPath}/the-loai?action=edit&id=${t.id}">Sửa</a>
                <form method="post" action="${pageContext.request.contextPath}/the-loai"
                      onsubmit="return confirm('Xóa thể loại này?');">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${t.id}">
                    <button type="submit" class="btn btn-sm btn-danger">Xóa</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty categories}">
        <tr><td colspan="4" class="empty">Chưa có thể loại nào.</td></tr>
    </c:if>
    </tbody>
</table>

<%@ include file="common/footer.jspf" %>
