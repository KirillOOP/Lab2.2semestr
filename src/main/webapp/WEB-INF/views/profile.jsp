<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Профіль користувача</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9; }
        .stats-box { border: 2px solid #007bff; padding: 15px; border-radius: 8px; width: 300px; margin-bottom: 20px; background: white; }
        table { border-collapse: collapse; width: 60%; background: white; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #007bff; color: white; }
    </style>
</head>
<body>
    <h2>👤 Профіль користувача: ${user.name}</h2>

    <div class="stats-box">
        <h3>📊 Статистика:</h3>
        <p>Всього задач: <b>${totalTasks}</b></p>
        <p>Виконано: <b style="color: green;">${completedTasks}</b></p>
    </div>

    <h3>📝 Ваші задачі:</h3>
    <table>
        <tr>
            <th>ID</th>
            <th>Назва задачі</th>
            <th>Статус</th>
        </tr>
        <c:forEach var="task" items="${user.tasks}">
            <tr>
                <td>${task.id}</td>
                <td>${task.title}</td>
                <td>
                    <c:choose>
                        <c:when test="${task.completed}">
                            <span style="color: green;">✅ Виконано</span>
                        </c:when>
                        <c:otherwise>
                            <span style="color: orange;">⏳ В процесі</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>