<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Todo List</title>
    <style>
        .done { color: green; font-weight: bold; }
        .pending { color: orange; }
    </style>
</head>
<body>

<h2>My Tasks</h2>

<jsp:include page="addTodo.jsp" />

<table border="1" cellpadding="8">
    <tr>
        <th>Task</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <c:forEach var="t" items="${todos}">
        <tr>
            <td>${t.title}</td>
            <td class="${t.status == 'Done' ? 'done' : 'pending'}">
                ${t.status}
            </td>
            <td>
                <c:if test="${t.status == 'Pending'}">
                    <a href="../todo?action=done&id=${t.id}">
                        Mark as Done
                    </a>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
