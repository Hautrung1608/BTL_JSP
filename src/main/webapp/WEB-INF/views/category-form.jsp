<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="isEdit" value="${category.id > 0}"/>
<c:set var="pageTitle" value="${isEdit ? 'Sửa thể loại' : 'Thêm thể loại'}"/>
<c:set var="activeMenu" value="theloai"/>
<%@ include file="common/header.jspf" %>

<h1>${pageTitle}</h1>

<form class="form" method="post" action="${pageContext.request.contextPath}/the-loai">
    <input type="hidden" name="action" value="save">
    <c:if test="${isEdit}"><input type="hidden" name="id" value="${category.id}"></c:if>

    <label>Tên thể loại *
        <input type="text" name="ten" required maxlength="100" value="${fn:escapeXml(category.ten)}">
    </label>
    <label>Mô tả
        <textarea name="moTa" rows="3" maxlength="255"><c:out value="${category.moTa}"/></textarea>
    </label>

    <div class="form-actions">
        <button type="submit" class="btn btn-primary">Lưu</button>
        <a class="btn" href="${pageContext.request.contextPath}/the-loai">Hủy</a>
    </div>
</form>

<%@ include file="common/footer.jspf" %>
