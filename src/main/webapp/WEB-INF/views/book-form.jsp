<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="isEdit" value="${book.id > 0}"/>
<c:set var="pageTitle" value="${isEdit ? 'Sửa sách' : 'Thêm sách'}"/>
<c:set var="activeMenu" value="sach"/>
<%@ include file="common/header.jspf" %>

<h1>${pageTitle}</h1>

<form class="form" method="post" action="${pageContext.request.contextPath}/sach">
    <input type="hidden" name="action" value="save">
    <c:if test="${isEdit}"><input type="hidden" name="id" value="${book.id}"></c:if>

    <label>Tiêu đề *
        <input type="text" name="tieuDe" required maxlength="200" value="${fn:escapeXml(book.tieuDe)}">
    </label>
    <div class="row">
        <label>Giá (₫) *
            <input type="number" name="gia" required min="0" step="1" value="${book.gia}">
        </label>
        <label>Số lượng
            <input type="number" name="soLuong" min="0" value="${book.soLuong}">
        </label>
        <label>Năm xuất bản
            <input type="number" name="namXuatBan" min="0" max="9999" value="${book.namXuatBan}">
        </label>
    </div>
    <div class="row">
        <label>Tác giả
            <select name="tacGiaId">
                <option value="">-- Chọn tác giả --</option>
                <c:forEach var="a" items="${authors}">
                    <option value="${a.id}" ${a.id == book.tacGiaId ? 'selected' : ''}><c:out value="${a.ten}"/></option>
                </c:forEach>
            </select>
        </label>
        <label>Thể loại
            <select name="theLoaiId">
                <option value="">-- Chọn thể loại --</option>
                <c:forEach var="t" items="${categories}">
                    <option value="${t.id}" ${t.id == book.theLoaiId ? 'selected' : ''}><c:out value="${t.ten}"/></option>
                </c:forEach>
            </select>
        </label>
    </div>

    <div class="form-actions">
        <button type="submit" class="btn btn-primary">Lưu</button>
        <a class="btn" href="${pageContext.request.contextPath}/sach">Hủy</a>
    </div>
</form>

<%@ include file="common/footer.jspf" %>
