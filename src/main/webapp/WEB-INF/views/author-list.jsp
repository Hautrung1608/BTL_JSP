<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Tác giả"/>
<c:set var="activeMenu" value="tacgia"/>
<%@ include file="common/header.jspf" %>

<div class="page-head">
    <h1>Danh sách tác giả</h1>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/tac-gia?action=new">+ Thêm tác giả</a>
</div>

<table class="table">
    <thead>
    <tr><th>ID</th><th>Tên</th><th>Quốc tịch</th><th class="num">Năm sinh</th><th>Thao tác</th></tr>
    </thead>
    <tbody>
    <c:forEach var="a" items="${authors}">
        <tr>
            <td>${a.id}</td>
            <td><c:out value="${a.ten}"/></td>
            <td><c:out value="${a.quocTich}"/></td>
            <td class="num">${a.namSinh}</td>
            <td class="actions">
                <a class="btn btn-sm" href="${pageContext.request.contextPath}/tac-gia?action=edit&id=${a.id}">Sửa</a>
                <form method="post" action="${pageContext.request.contextPath}/tac-gia"
                      onsubmit="return confirm('Xóa tác giả này?');">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${a.id}">
                    <button type="submit" class="btn btn-sm btn-danger">Xóa</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty authors}">
        <tr><td colspan="5" class="empty">Chưa có tác giả nào.</td></tr>
    </c:if>
    </tbody>
</table>

<%@ include file="common/footer.jspf" %>
