# Task Manager — MVC Web Application

Веб-застосунок керування завданнями, що демонструє архітектурний підхід **Model-View-Controller** з використанням технологій Java EE: Servlet API, JSP та JSTL.

---

## Функціональні можливості

| Сценарій | HTTP-метод | URL |
|---|---|---|
| Переглянути список задач | GET | `/tasks` |
| Фільтрувати задачі | GET | `/tasks?filter=active` або `?filter=completed` |
| Додати нову задачу | POST | `/addTask` |
| Позначити задачу виконаною | GET | `/completeTask?id={id}` |
| Видалити задачу | GET | `/deleteTask?id={id}` |

---

## Структура проєкту

```
task-manager/
├── pom.xml                                         # Maven-конфігурація
└── src/
    └── main/
        ├── java/
        │   └── com/taskmanager/
        │       ├── model/
        │       │   └── Task.java                   # Модель — сутність задачі
        │       ├── repository/
        │       │   └── TaskRepository.java         # Репозиторій (in-memory сховище)
        │       └── controller/
        │           ├── TaskController.java         # GET /tasks — відображення списку
        │           ├── AddTaskController.java      # POST /addTask — додавання
        │           ├── CompleteTaskController.java # GET /completeTask — виконання
        │           └── DeleteTaskController.java   # GET /deleteTask — видалення
        └── webapp/
            ├── index.jsp                           # Редирект на /tasks
            ├── css/
            │   └── style.css                       # Стилі інтерфейсу
            └── WEB-INF/
                ├── web.xml                         # Дескриптор розгортання
                └── views/
                    └── tasks.jsp                   # Представлення — список задач
```

### Компоненти MVC

| Шар | Класи / Файли | Відповідальність |
|---|---|---|
| **Model** | `Task`, `TaskRepository` | Сутність даних та їхнє зберігання |
| **View** | `tasks.jsp`, `style.css` | Відображення HTML-інтерфейсу |
| **Controller** | `*Controller.java` | Обробка HTTP-запитів, координація M та V |

---

## Залежності

| Бібліотека | Версія | Опис |
|---|---|---|
| `jakarta.servlet-api` | 6.0.0 | Servlet API (provided — надається Tomcat) |
| `jakarta.servlet.jsp-api` | 3.1.1 | JSP API (provided — надається Tomcat) |
| `jakarta.servlet.jsp.jstl-api` | 3.0.0 | JSTL API |
| `jakarta.servlet.jsp.jstl` | 3.0.1 | Реалізація JSTL (GlassFish) |

> **Примітка:** `servlet-api` та `jsp-api` мають scope `provided` — вони не пакуються у WAR, оскільки вже входять до складу Apache Tomcat.

---

## Вимоги до середовища

- **Java** 20+
- **Maven** 3.8+
- **Apache Tomcat** 10.1+ (підтримує Jakarta EE 10 / Servlet 6.0)

---

## Збірка та запуск

### 1. Клонування / розпакування проєкту

```bash
cd task-manager
```

### 2. Збірка WAR-файлу

```bash
mvn clean package
```

Після успішної збірки у директорії `target/` з'явиться файл `task-manager.war`.

### 3. Розгортання на Apache Tomcat

**Варіант А — ручне розгортання:**

1. Скопіюйте `target/task-manager.war` до директорії `<TOMCAT_HOME>/webapps/`
2. Запустіть або перезапустіть Tomcat:
   ```bash
   <TOMCAT_HOME>/bin/startup.sh       # Linux / macOS
   <TOMCAT_HOME>\bin\startup.bat      # Windows
   ```
3. Відкрийте у браузері: [http://localhost:8080/task-manager](http://localhost:8080/task-manager)

**Варіант Б — запуск через Maven Tomcat Plugin** *(якщо вбудований плагін доступний):*

```bash
mvn tomcat10:run
```

Застосунок буде доступний за адресою: [http://localhost:8080/](http://localhost:8080/)

### 4. Перевірка роботи

| Дія | URL |
|---|---|
| Відкрити список задач | `http://localhost:8080/tasks` |
| Фільтр — лише активні | `http://localhost:8080/tasks?filter=active` |
| Фільтр — лише виконані | `http://localhost:8080/tasks?filter=completed` |

---

## Архітектурні особливості

- **Всі JSP-представлення захищені** — розміщені в `WEB-INF/views/` і недоступні для прямого запиту з браузера. Доступ — виключно через контролери (`RequestDispatcher.forward()`).
- **Генерація ID** у `TaskRepository` реалізована через `AtomicInteger` — безпечна для потоків, хоча в навчальному прикладі одного потоку достатньо.
- **Валідація введення** — порожні або пробільні назви задач ігноруються в `AddTaskController`.
- **PRG-патерн** (Post/Redirect/Get) — після кожної модифікуючої операції відбувається HTTP-редирект на `/tasks`, що виключає повторне відправлення форми при оновленні сторінки.

---

## Розширення системи

Архітектура дозволяє легко додати:

- Підключення реальної БД (замінити `TaskRepository` на JPA/JDBC реалізацію)
- Автентифікацію користувачів (Jakarta Security / Filter)
- REST API (окремі сервлети з JSON-відповідями)
- JSF-варіант представлення (розглядається в теоретичній частині завдання)
