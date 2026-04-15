import com.taskmanager.model.Task;
import com.taskmanager.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    private User user;
    private Task task1;
    private Task task2;

    @BeforeEach
    public void setUp() {
        user = new User(1, "Тест Користувач");
        task1 = new Task(101, "Написати код");
        task2 = new Task(102, "Здати звіт");
        task2.setCompleted(true);
    }

    // тест 1. проверка правильности привязки задачи к пользователю
    @Test
    public void testTaskBindingToUser() {
        user.addTask(task1);

        assertEquals(user, task1.getOwner(), "Об'єкт owner в задачі має вказувати на користувача");
        assertTrue(user.getTasks().contains(task1), "Користувач повинен мати цю задачу в списку");
    }

    // тест 2. проверка получения списка задач конкретного пользователя
    @Test
    public void testGetUserTasksList() {
        user.addTask(task1);
        user.addTask(task2);

        assertEquals(2, user.getTasks().size(), "Розмір списку задач має дорівнювати 2");
        assertEquals("Написати код", user.getTasks().get(0).getTitle());
    }

    // тест 3. проверка работы сервиса формирования статистики пользователя
    @Test
    public void te*stUserStatisticsCalculation() {
        user.addTask(task1); // Статус: false (в процессе)
        user.addTask(task2); // Статус: true  (выполнено)

        long totalTasks = user.getTasks().size();
        long completedTasks = user.getTasks().stream().filter(Task::isCompleted).count();

        assertEquals(2, totalTasks, "Загальна кількість задач має бути 2");
        assertEquals(1, completedTasks, "Кількість виконаних задач має бути 1");
    }
}