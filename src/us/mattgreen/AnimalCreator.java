package us.mattgreen;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Class for gathering user input to create and add animals to the zoo list
 */
public class AnimalCreator {
    private Scanner scanner;
    private ArrayList<Talkable> animalList;
    
    public AnimalCreator(ArrayList<Talkable> animalList) {
        this.scanner = new Scanner(System.in);
        this.animalList = animalList;
    }
    
    /**
     * Main method to create and add an animal based on user input
     */
    public void createAndAddAnimal() {
        try {
            System.out.println("What type of animal do you want to create?");
            System.out.println("1. Dog");
            System.out.println("2. Cat");
            System.out.println("3. Teacher");
            System.out.print("Enter choice (1-3): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    createDog();
                    break;
                case 2:
                    createCat();
                    break;
                case 3:
                    createTeacher();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid choice. Please enter 1, 2, or 3.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number.");
            scanner.nextLine(); // clear invalid input
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Creates a Dog object based on user input
     */
    private void createDog() throws Exception {
        System.out.print("Enter dog's name: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        
        System.out.print("Is the dog friendly? (true/false): ");
        try {
            boolean friendly = scanner.nextBoolean();
            scanner.nextLine(); // consume newline
            
            Dog dog = new Dog(friendly, name);
            animalList.add(dog);
            System.out.println("Dog '" + name + "' added successfully!");
        } catch (InputMismatchException e) {
            scanner.nextLine(); // clear invalid input
            throw new IllegalArgumentException("Please enter 'true' or 'false' for friendly status.");
        }
    }
    
    /**
     * Creates a Cat object based on user input
     */
    private void createCat() throws Exception {
        System.out.print("Enter cat's name: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        
        System.out.print("Enter number of mice killed: ");
        try {
            int mousesKilled = scanner.nextInt();
            scanner.nextLine(); // consume newline
            if (mousesKilled < 0) {
                throw new IllegalArgumentException("Number of mice killed cannot be negative.");
            }
            
            Cat cat = new Cat(mousesKilled, name);
            animalList.add(cat);
            System.out.println("Cat '" + name + "' added successfully!");
        } catch (InputMismatchException e) {
            scanner.nextLine(); // clear invalid input
            throw new IllegalArgumentException("Please enter a valid whole number for mice killed.");
        }
    }
    
    /**
     * Creates a Teacher object based on user input
     */
    private void createTeacher() throws Exception {
        System.out.print("Enter teacher's name: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        
        System.out.print("Enter teacher's age: ");
        try {
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline
            if (age < 0 || age > 150) {
                throw new IllegalArgumentException("Age must be between 0 and 150.");
            }
            
            Teacher teacher = new Teacher(age, name);
            animalList.add(teacher);
            System.out.println("Teacher '" + name + "' added successfully!");
        } catch (InputMismatchException e) {
            scanner.nextLine(); // clear invalid input
            throw new IllegalArgumentException("Please enter a valid whole number for age.");
        }
    }
}