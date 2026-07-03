import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] id = new int[10];
        String[] name = new String[10];
        int[] age = new int[10];
        String[] course = new String[10];
        double[] grade = new double[10];
        boolean[] enrolled = new boolean[10];

        int count = 0, choice;

        do {
            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by ID");
            System.out.println("4. View Statistics");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count == 10) {
                        System.out.println("Student list is full.");
                        break;
                    }

                    System.out.print("Student ID: ");
                    id[count] = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Full Name: ");
                    name[count] = sc.nextLine();

                    do {
                        System.out.print("Age: ");
                        age[count] = sc.nextInt();
                    } while (age[count] <= 0);

                    sc.nextLine();

                    System.out.print("Course: ");
                    course[count] = sc.nextLine();

                    do {
                        System.out.print("Grade: ");
                        grade[count] = sc.nextDouble();
                    } while (grade[count] < 0 || grade[count] > 100);

                    System.out.print("Enrolled (true/false): ");
                    enrolled[count] = sc.nextBoolean();

                    count++;
                    System.out.println("Student added!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No records.");
                        break;
                    }

                    System.out.println("\nID\tName\t\tAge\tCourse\tGrade\tStanding");
                    for (int i = 0; i < count; i++) {
                        String standing = (grade[i] >= 90) ? "Dean's Lister"
                                : (grade[i] >= 75) ? "Passed" : "Failed";

                        System.out.println(id[i] + "\t" + name[i] + "\t" + age[i]
                                + "\t" + course[i] + "\t" + grade[i]
                                + "\t" + standing);
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int search = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (id[i] == search) {
                            String standing = (grade[i] >= 90) ? "Dean's Lister"
                                    : (grade[i] >= 75) ? "Passed" : "Failed";

                            System.out.println("\nID: " + id[i]);
                            System.out.println("Name: " + name[i]);
                            System.out.println("Age: " + age[i]);
                            System.out.println("Course: " + course[i]);
                            System.out.println("Grade: " + grade[i]);
                            System.out.println("Enrolled: " + enrolled[i]);
                            System.out.println("Standing: " + standing);
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found.");
                    break;

                case 4:
                    if (count == 0) {
                        System.out.println("No records.");
                        break;
                    }

                    double total = 0, highest = grade[0];
                    int top = 0;

                    for (int i = 0; i < count; i++) {
                        total += grade[i];
                        if (grade[i] > highest) {
                            highest = grade[i];
                            top = i;
                        }
                    }

                    String standing = (grade[top] >= 90) ? "Dean's Lister"
                            : (grade[top] >= 75) ? "Passed" : "Failed";

                    System.out.println("\nTotal Students: " + count);
                    System.out.printf("Average Grade : %.2f%n", total / count);
                    System.out.printf("Top Student   : %s (%.1f) %s%n",
                            name[top], grade[top], standing);
                    break;

                case 5:
                    System.out.println("  █████████  █████   █████████      ███████   \n" +
                            "  ███░░░░░███░░███   ███░░░░░███   ███░░░░░███ \n" +
                            " ███     ░░░  ░███  ░███    ░███  ███     ░░███\n" +
                            "░███          ░███  ░███████████ ░███      ░███\n" +
                            "░███          ░███  ░███░░░░░███ ░███      ░███\n" +
                            "░░███     ███ ░███  ░███    ░███ ░░███     ███ \n" +
                            " ░░█████████  █████ █████   █████ ░░░███████░  \n" +
                            "  ░░░░░░░░░  ░░░░░ ░░░░░   ░░░░░    ░░░░░░░    ");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}