public class Epic extends Task {
    protected String[] subtasks;
    public Epic(int id, String[] subtasks) {
            super(id); // вызов родительского конструктора
            this.subtasks = subtasks; // заполнение своих полей
    }

    public String[] getSubtasks() {
            return subtasks;
    }

    @Override
    public boolean matches(String query) {
        for (String subtask : subtasks) { // перебираем подзадачи
            if (subtask.contains(query)) { // если хоть одна содержит искомое — эпик подходит
                return true;
            }
        }
        return false; // ни одна подзадача не совпала
    }
}