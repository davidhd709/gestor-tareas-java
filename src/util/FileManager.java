package util;

import model.Task;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final String filePath;

    public FileManager(String filePath) {
        this.filePath = filePath;
    }

    // Guardamos cada tarea en una línea separada con formato:
    // id|title|description|completed|createdAt
    public void saveTasks(List<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Task task : tasks) {
                writer.write(task.getId() + "|" +
                        escape(task.getTitle()) + "|" +
                        escape(task.getDescription()) + "|" +
                        task.isCompleted() + "|" +
                        task.getCreatedAt());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("❌ Error guardando tareas: " + e.getMessage());
        }
    }

    public List<Task> loadTasks() {
        File file = new File(filePath);
        if (!file.exists()) return new ArrayList<>();

        List<Task> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length != 5) continue;

                int id = Integer.parseInt(parts[0]);
                String title = unescape(parts[1]);
                String description = unescape(parts[2]);
                boolean completed = Boolean.parseBoolean(parts[3]);
                LocalDateTime createdAt = LocalDateTime.parse(parts[4]);

                tasks.add(new Task(id, title, description, completed, createdAt));
            }
        } catch (Exception e) {
            System.out.println("❌ Error cargando tareas: " + e.getMessage());
        }
        return tasks;
    }

    private String escape(String text) {
        return text.replace("\n", "\\n").replace("|", "\\p");
    }

    private String unescape(String text) {
        return text.replace("\\n", "\n").replace("\\p", "|");
    }
}
