import model.Task;
import service.TaskService;
import util.FileManager;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskService taskService = new TaskService(new FileManager("tasks.txt"));

        while (true) {
            printMenu();
            int option = readInt(sc, "Elige una opción: ");

            switch (option) {
                case 1 -> createTask(sc, taskService);
                case 2 -> listTasks(taskService);
                case 3 -> markCompleted(sc, taskService);
                case 4 -> editTask(sc, taskService);
                case 5 -> deleteTask(sc, taskService);
                case 0 -> {
                    System.out.println("👋 Saliendo... ¡Éxitos!");
                    return;
                }
                default -> System.out.println("⚠️ Opción inválida.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== GESTOR DE TAREAS (JAVA) =====");
        System.out.println("1. Crear tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Marcar como completada");
        System.out.println("4. Editar tarea");
        System.out.println("5. Eliminar tarea");
        System.out.println("0. Salir");
    }

    private static void createTask(Scanner sc, TaskService service) {
        System.out.print("Título: ");
        String title = sc.nextLine().trim();

        while (title.isBlank()) {
            System.out.print("⚠️ El título no puede estar vacío. Título: ");
            title = sc.nextLine().trim();
        }

        System.out.print("Descripción: ");
        String desc = sc.nextLine().trim();

        Task task = service.createTask(title, desc);
        System.out.println("✅ Tarea creada: " + task);
    }

    private static void listTasks(TaskService service) {
        List<Task> tasks = service.listTasks();
        if (tasks.isEmpty()) {
            System.out.println("📭 No hay tareas registradas.");
            return;
        }
        System.out.println("\n--- LISTA DE TAREAS ---");
        for (Task t : tasks) System.out.println(t);
    }

    private static void markCompleted(Scanner sc, TaskService service) {
        int id = readInt(sc, "ID de la tarea a completar: ");
        boolean ok = service.markCompleted(id);
        System.out.println(ok ? "✅ Tarea marcada como completada." : "❌ No se encontró una tarea con ese ID.");
    }

    private static void editTask(Scanner sc, TaskService service) {
        int id = readInt(sc, "ID de la tarea a editar: ");

        System.out.print("Nuevo título (Enter para no cambiar): ");
        String newTitle = sc.nextLine();

        System.out.print("Nueva descripción (Enter para no cambiar): ");
        String newDesc = sc.nextLine();

        boolean ok = service.updateTask(id, newTitle, newDesc);
        System.out.println(ok ? "✅ Tarea actualizada." : "❌ No se encontró una tarea con ese ID.");
    }

    private static void deleteTask(Scanner sc, TaskService service) {
        int id = readInt(sc, "ID de la tarea a eliminar: ");
        boolean ok = service.deleteTask(id);
        System.out.println(ok ? "🗑️ Tarea eliminada." : "❌ No se encontró una tarea con ese ID.");
    }

    private static int readInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Ingresa un número válido.");
            }
        }
    }
}
