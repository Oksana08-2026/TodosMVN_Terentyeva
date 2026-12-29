import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TodosTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = { "Молоко", "Яйца", "Хлеб" };
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = { simpleTask, epic, meeting };
        Task[] actual = todos.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindWhenEmptyTodos() { // пустой список — поиск ничего не находит
        Todos todos = new Todos();

        Task[] expected = {};
        Task[] actual = todos.search("Молоко");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddOneTask() { // добавление одной задачи
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        Todos todos = new Todos();
        todos.add(simpleTask);

        Task[] expected = { simpleTask };
        Task[] actual = todos.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindNothingWhenNoMatches() { // задачи есть, но ни одна не подходит
        Todos todos = new Todos();
        todos.add(new SimpleTask(5, "Позвонить родителям"));
        todos.add(new Epic(55, new String[]{ "Молоко", "Яйца", "Хлеб" }));

        Task[] expected = {};
        Task[] actual = todos.search("Отпуск");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchInSimpleTask() { // находит SimpleTask по названию
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        Todos todos = new Todos();
        todos.add(simpleTask);

        Task[] expected = { simpleTask };
        Task[] actual = todos.search("Позвонить");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchInEpic() { // находит Epic по подзадаче
        Epic epic = new Epic(55, new String[]{ "Молоко", "Яйца", "Хлеб" });

        Todos todos = new Todos();
        todos.add(epic);

        Task[] expected = { epic };
        Task[] actual = todos.search("Молоко");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchInMeetingByTopic() { // находит Meeting по теме
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(meeting);

        Task[] expected = { meeting };
        Task[] actual = todos.search("Выкатка");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchInMeetingByProject() { // находит Meeting по проекту
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(meeting);

        Task[] expected = { meeting };
        Task[] actual = todos.search("НетоБанк");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldNotSearchInMeetingByStart() { // Meeting не ищется по времени старта
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(meeting);

        Task[] expected = {};
        Task[] actual = todos.search("вторник");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindSeveralTasks() { // один запрос подходит нескольким задачам разных типов
        SimpleTask simpleTask = new SimpleTask(5, "Приложение к отчёту");

        Epic epic = new Epic(55, new String[]{ "Молоко", "Яйца", "Хлеб" });

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        // "Приложение" есть в названии SimpleTask и в теме Meeting
        Task[] expected = { simpleTask, meeting };
        Task[] actual = todos.search("Приложение");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldKeepAddOrderInResult() { // порядок в результате — как порядок добавления
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );
        SimpleTask simpleTask = new SimpleTask(5, "Приложение к отчёту");

        Todos todos = new Todos();
        todos.add(meeting);
        todos.add(simpleTask);

        Task[] expected = { meeting, simpleTask };
        Task[] actual = todos.search("Приложение");
        Assertions.assertArrayEquals(expected, actual);
    }

}
