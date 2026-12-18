<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="isEdit" value="${author.id > 0}"/>
<c:set var="pageTitle" value="${isEdit ? 'Sửa tác giả' : 'Thêm tác giả'}"/>
<c:set var="activeMenu" value="tacgia"/>
<%@ include file="common/header.jspf" %>

<h1>${pageTitle}</h1>

<form class="form" method="post" action="${pageContext.request.contextPath}/tac-gia">
    <input type="hidden" name="action" value="save">
    <c:if test="${isEdit}"><input type="hidden" name="id" value="${author.id}"></c:if>

    <label>Tên tác giả *
        <input type="text" name="ten" required maxlength="100" value="${fn:escapeXml(author.ten)}">
    </label>
    <div class="row">
        <label>Quốc tịch
            <input type="text" name="quocTich" maxlength="50" value="${fn:escapeXml(author.quocTich)}">
        </label>
        <label>Năm sinh
            <input type="number" name="namSinh" min="0" max="9999" value="${author.namSinh}">
        </label>
    </div>

    <div class="form-actions">
        <button type="submit" class="btn btn-primary">Lưu</button>
        <a class="btn" href="${pageContext.request.contextPath}/tac-gia">Hủy</a>
    </div>
</form>

<%@ include file="common/footer.jspf" %>
