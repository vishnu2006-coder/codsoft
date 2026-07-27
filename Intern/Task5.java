import java.util.ArrayList;
import java.util.Scanner;

class Course {
    String code;
    String title;
    String description;
    int capacity;
    int enrolled;
    String schedule;

    Course(String code, String title, String description, int capacity, String schedule) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
        this.enrolled = 0;
    }

    void displayCourse() {
        System.out.println("--------------------------------");
        System.out.println("Course Code : " + code);
        System.out.println("Title       : " + title);
        System.out.println("Description : " + description);
        System.out.println("Schedule    : " + schedule);
        System.out.println("Available Seats : " + (capacity - enrolled));
    }
}

class Student {
    int studentId;
    String name;
    ArrayList<String> registeredCourses = new ArrayList<>();

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    void showRegisteredCourses() {
        if (registeredCourses.isEmpty()) {
            System.out.println("No courses registered.");
        } else {
            System.out.println("Registered Courses:");
            for (String course : registeredCourses) {
                System.out.println(course);
            }
        }
    }
}

public class Task5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Course[] courses = {
                new Course("CS101", "Java Programming", "Core Java Basics", 3, "Mon 10 AM"),
                new Course("CS102", "Data Structures", "Arrays and Linked Lists", 2, "Tue 11 AM"),
                new Course("CS103", "Database", "SQL and DBMS", 2, "Wed 2 PM")
        };

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(id, name);

        int choice;

        do {
            System.out.println("\n===== COURSE REGISTRATION SYSTEM =====");
            System.out.println("1. View Courses");
            System.out.println("2. Register Course");
            System.out.println("3. Drop Course");
            System.out.println("4. View Registered Courses");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Course c : courses) {
                        c.displayCourse();
                    }
                    break;

                case 2:
                    System.out.print("Enter Course Code to Register: ");
                    String regCode = sc.next();

                    boolean found = false;

                    for (Course c : courses) {
                        if (c.code.equalsIgnoreCase(regCode)) {
                            found = true;

                            if (student.registeredCourses.contains(c.code)) {
                                System.out.println("Already Registered.");
                            } else if (c.enrolled < c.capacity) {
                                student.registeredCourses.add(c.code);
                                c.enrolled++;
                                System.out.println("Course Registered Successfully.");
                            } else {
                                System.out.println("No Seats Available.");
                            }
                        }
                    }

                    if (!found)
                        System.out.println("Invalid Course Code.");

                    break;

                case 3:
                    System.out.print("Enter Course Code to Drop: ");
                    String dropCode = sc.next();

                    boolean removed = false;

                    for (Course c : courses) {
                        if (student.registeredCourses.remove(dropCode.toUpperCase())) {
                            c.enrolled--;
                            removed = true;
                            System.out.println("Course Dropped Successfully.");
                            break;
                        }
                    }

                    if (!removed)
                        System.out.println("Course Not Registered.");

                    break;

                case 4:
                    student.showRegisteredCourses();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}