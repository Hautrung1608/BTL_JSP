<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="Danh sách sách"/>
<c:set var="activeMenu" value="sach"/>
<%@ include file="common/header.jspf" %>

<div class="page-head">
    <h1>Danh sách sách</h1>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/sach?action=new">+ Thêm sách</a>
</div>

<%-- Form tìm kiếm theo tiêu đề và khoảng giá --%>
<form class="search" method="get" action="${pageContext.request.contextPath}/sach">
    <label>Tiêu đề
        <input type="text" name="q" value="${fn:escapeXml(param.q)}" placeholder="Nhập tiêu đề sách...">
    </label>
    <label>Giá từ
        <input type="number" name="giaTu" min="0" step="1000" value="${fn:escapeXml(param.giaTu)}" placeholder="0">
    </label>
    <label>Giá đến
        <input type="number" name="giaDen" min="0" step="1000" value="${fn:escapeXml(param.giaDen)}" placeholder="1000000">
    </label>
    <button type="submit" class="btn btn-primary">Tìm kiếm</button>
    <a class="btn" href="${pageContext.request.contextPath}/sach">Hiển thị tất cả</a>
</form>

<c:if test="${not empty searchError}">
    <div class="alert alert-error"><c:out value="${searchError}"/></div>
</c:if>

<p class="muted">
    <c:choose>
        <c:when test="${searching}">Tìm thấy <strong>${fn:length(books)}</strong> sách phù hợp.</c:when>
        <c:otherwise>Tổng cộng <strong>${fn:length(books)}</strong> sách.</c:otherwise>
    </c:choose>
</p>

<table class="table">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tiêu đề</th>
        <th>Tác giả</th>
        <th>Thể loại</th>
        <th class="num">Giá</th>
        <th class="num">Số lượng</th>
        <th class="num">Năm XB</th>
        <th>Thao tác</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="b" items="${books}">
        <tr>
            <td>${b.id}</td>
            <td><c:out value="${b.tieuDe}"/></td>
            <td><c:out value="${b.tenTacGia}" default="—"/></td>
            <td><c:out value="${b.tenTheLoai}" default="—"/></td>
            <td class="num"><fmt:formatNumber value="${b.gia}" pattern="#,##0"/> ₫</td>
            <td class="num">${b.soLuong}</td>
            <td class="num">${b.namXuatBan}</td>
            <td class="actions">
                <a class="btn btn-sm" href="${pageContext.request.contextPath}/sach?action=edit&id=${b.id}">Sửa</a>
                <form method="post" action="${pageContext.request.contextPath}/sach"
                      onsubmit="return confirm('Xóa sách này?');">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${b.id}">
                    <button type="submit" class="btn btn-sm btn-danger">Xóa</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty books}">
        <tr><td colspan="8" class="empty">Không có sách nào.</td></tr>
    </c:if>
    </tbody>
</table>

<%@ include file="common/footer.jspf" %>
