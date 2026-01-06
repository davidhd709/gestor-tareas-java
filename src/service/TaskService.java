package service;

import model.Task;
import util.FileManager;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskService {
    private final List<Task> tasks;
    private final FileManager fileManager;
    private int nextId;

    public TaskService(FileManager fileManager) {
        this.fileManager = fileManager;
        this.tasks = new ArrayList<>(fileManager.loadTasks());
        this.nextId = calculateNextId();
    }

    private int calculateNextId() {
        int maxId = 0;
        for (Task t : tasks) {
            if (t.getId() > maxId) maxId = t.getId();
        }
        return maxId + 1;
    }

    public Task createTask(String title, String description) {
        Task task = new Task(nextId++, title, description, false, LocalDateTime.now());
        tasks.add(task);
        persist();
        return task;
    }

    public List<Task> listTasks() {
        return new ArrayList<>(tasks);
    }

    public boolean markCompleted(int id) {
        Optional<Task> found = findById(id);
        if (found.isEmpty()) return false;
        found.get().setCompleted(true);
        persist();
        return true;
    }

    public boolean updateTask(int id, String newTitle, String newDescription) {
        Optional<Task> found = findById(id);
        if (found.isEmpty()) return false;

        if (newTitle != null && !newTitle.isBlank()) found.get().setTitle(newTitle);
        if (newDescription != null && !newDescription.isBlank()) found.get().setDescription(newDescription);

        persist();
        return true;
    }

    public boolean deleteTask(int id) {
        Optional<Task> found = findById(id);
        if (found.isEmpty()) return false;
        tasks.remove(found.get());
        persist();
        return true;
    }

    private Optional<Task> findById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }

    private void persist() {
        fileManager.saveTasks(tasks);
    }
}
