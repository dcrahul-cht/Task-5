
import java.util.ArrayList;
import java.util.Scanner;

class Course {
    String code, title, description, schedule;
    int capacity;
    int registered = 0;

    Course(String code, String title, String description,
           int capacity, String schedule) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
    }

    void display() {
        System.out.println("\nCourse Code: " + code);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Schedule: " + schedule);
        System.out.println("Available Slots: " +
                           (capacity - registered));
    }
}

class Student {
    String id, name;
    ArrayList<String> registeredCourses = new ArrayList<>();

    Student(String id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class CourseRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Course> courses = new ArrayList<>();

        courses.add(new Course("C101", "Java Programming",
                "Learn Java basics", 2, "Monday 10 AM"));

        courses.add(new Course("C102", "Python Programming",
                "Learn Python basics", 2, "Tuesday 11 AM"));

        courses.add(new Course("C103", "Database Management",
                "Learn DBMS concepts", 2, "Wednesday 9 AM"));

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(id, name);

        int choice;

        do {
            System.out.println("\n===== COURSE REGISTRATION =====");
            System.out.println("1. View Courses");
            System.out.println("2. Register Course");
            System.out.println("3. View Registered Courses");
            System.out.println("4. Drop Course");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    for (Course c : courses) {
                        c.display();
                    }
                    break;

                case 2:
                    System.out.print("Enter Course Code: ");
                    String registerCode = sc.nextLine();

                    Course selected = null;

                    for (Course c : courses) {
                        if (c.code.equalsIgnoreCase(registerCode)) {
                            selected = c;
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Course not found!");
                    } else if (student.registeredCourses.contains(
                            selected.code)) {
                        System.out.println("Already registered!");
                    } else if (selected.registered >= selected.capacity) {
                        System.out.println("No available slots!");
                    } else {
                        student.registeredCourses.add(selected.code);
                        selected.registered++;
                        System.out.println("Registration successful!");
                    }
                    break;

                case 3:
                    System.out.println("\nStudent: " + student.name);
                    System.out.println("Registered Courses:");

                    if (student.registeredCourses.isEmpty()) {
                        System.out.println("No courses registered.");
                    } else {
                        for (String courseCode :
                                student.registeredCourses) {
                            System.out.println(courseCode);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Course Code to drop: ");
                    String dropCode = sc.nextLine();

                    if (student.registeredCourses.remove(dropCode)) {
                        for (Course c : courses) {
                            if (c.code.equalsIgnoreCase(dropCode)) {
                                c.registered--;
                                break;
                            }
                        }
                        System.out.println("Course dropped successfully!");
                    } else {
                        System.out.println("You are not registered for this course!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Course Registration System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
