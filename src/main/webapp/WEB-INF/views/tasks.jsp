<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Task Manager</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">
    <header>
        <h1>📋 Task Manager</h1>
        <p class="subtitle">Система керування завданнями — MVC демонстрація</p>
    </header>

    <!-- ===== Форма додавання задачі ===== -->
    <section class="add-form">
        <h2>Нова задача</h2>
        <form action="${pageContext.request.contextPath}/addTask" method="post">
            <div class="form-row">
                <input type="text"
                       name="title"
                       placeholder="Введіть назву задачі..."
                       required
                       maxlength="200"
                       class="input-text"/>
                <button type="submit" class="btn btn-primary">Додати</button>
            </div>
        </form>
    </section>

    <!-- ===== Фільтри ===== -->
    <section class="filters">
        <span class="filter-label">Фільтр:</span>
        <a href="${pageContext.request.contextPath}/tasks"
           class="btn btn-filter ${currentFilter == 'all' ? 'active' : ''}">
            Всі
        </a>
        <a href="${pageContext.request.contextPath}/tasks?filter=active"
           class="btn btn-filter ${currentFilter == 'active' ? 'active' : ''}">
            Активні
        </a>
        <a href="${pageContext.request.contextPath}/tasks?filter=completed"
           class="btn btn-filter ${currentFilter == 'completed' ? 'active' : ''}">
            Виконані
        </a>
    </section>

    <!-- ===== Таблиця задач ===== -->
    <section class="task-list">
        <c:choose>
            <c:when test="${empty tasks}">
                <div class="empty-state">
                    <p>Задач не знайдено.</p>
                </div>
            </c:when>
            <c:otherwise>
                <table class="task-table">
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Назва</th>
                            <th>Статус</th>
                            <th>Дії</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="task" items="${tasks}">
                            <tr class="${task.completed ? 'row-completed' : ''}">
                                <td class="col-id">${task.id}</td>
                                <td class="col-title">${task.title}</td>
                                <td class="col-status">
                                    <c:choose>
                                        <c:when test="${task.completed}">
                                            <span class="badge badge-done">✓ Виконано</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-active">● Активна</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td class="col-actions">
                                    <c:if test="${!task.completed}">
                                        <a href="${pageContext.request.contextPath}/completeTask?id=${task.id}"
                                           class="btn btn-success btn-sm"
                                           title="Позначити як виконане">
                                            Виконати
                                        </a>
                                    </c:if>
                                    <a href="${pageContext.request.contextPath}/deleteTask?id=${task.id}"
                                       class="btn btn-danger btn-sm"
                                       title="Видалити задачу"
                                       onclick="return confirm('Видалити задачу «${task.title}»?')">
                                        Видалити
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <!-- Лічильник задач -->
                <div class="task-count">
                    Показано задач: <strong>${tasks.size()}</strong>
                </div>
            </c:otherwise>
        </c:choose>
    </section>

</div>

</body>
</html>
