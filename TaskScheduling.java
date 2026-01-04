//importing necessary libraries
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

//Encapsulation and Abstraction
class Task {
    String description;
    int isCompleted = 0;

    Task(String description) {
        this.description = description;
    }

    //Marks the task as completed
    void markAsCompleted() {
        this.isCompleted = 1;
    }

    //Polymorphism
    @Override
    public String toString() {
        String status;
        if (isCompleted == 1) {
            status = "[X] ";
        }
        else {
            status = "[ ] ";
        }
        return status + description;
    }
}

public class TaskScheduling {
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int exit = 0;
        System.out.println("Task Scheduling ^_^ ");
        while (exit != 1) {
            System.out.println("\n1. Add Task\n2. View Tasks\n3. Mark Task as Completed\n4. Remove Task\n5. Exit");
            System.out.print("Choose an option: ");
           
            int option = sc.nextInt();
            sc.nextLine(); //Fix scanner issue
           
            switch (option) {
                case 1:
                    addTask(); //calling addTask method
                    break;
                case 2:
                    showTasks(); //calling showTasks method
                    break;
                case 3:
                    markTaskCompleted(); //calling markTaskcompleted method
                    break;
                case 4:
                    removeTask(); //calling removeTask method
                    break;
                case 5:
                    exit = 1;
                    System.out.println("Exited the Application.\nGoodbye! -_-");
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    //method to add tasks
    private static void addTask() {
        System.out.print("Enter the task: ");
        String description = sc.nextLine();
        tasks.add(new Task(description));
        System.out.println("Task added.");
    }

    //method to show all tasks
    private static void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("\nYour Schedule:");
            for (int i=0;i<tasks.size();i++) {
                System.out.println((i+1) + ". " + tasks.get(i));
            }
        }
    }

    //method to mark task completed
    private static void markTaskCompleted() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available to mark.");
        }
        else {
            showTasks();
            System.out.print("Choose the completed task: ");
            //Exception handling for wrong data type
            try {
                int taskNum = sc.nextInt();
                if (taskNum > 0 && taskNum <= tasks.size()) {
                    tasks.get(taskNum - 1).markAsCompleted();
                    System.out.println("Congrats!, Task completed.");
                }
                else {
                    System.out.println("Invalid task number!\nPlease enter a valid number.");
                }
            }
            catch (InputMismatchException e) {
                System.out.println("InputMismatchException! Please enter a valid task number!");
                sc.nextLine();
            }
        }
    }

    //method to remove task 
    private static void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available to remove.");
        }
        else {
            showTasks();
            System.out.print("Enter task number to remove: ");
            //Exception Handling for wrong data type
            try {  
                int taskNum = sc.nextInt();
                if (taskNum > 0 && taskNum <= tasks.size()) {
                    tasks.remove(taskNum - 1);
                    System.out.println("Task removed Successfully!");
                }
                else {
                    System.out.println("Invalid task number! Please enter a valid task number!");
                }
            }
            catch (InputMismatchException e) {
                System.out.println("InputMismatchException!\nPlease enter a valid task number.");
                sc.nextLine();
            }
        }
    }
}
