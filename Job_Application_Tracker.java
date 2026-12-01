import java.util.ArrayList;
import java.util.Scanner;

class JobApplication {
    String company;
    String role;
    String status;

    JobApplication(String company, String role, String status) {
        this.company = company;
        this.role = role;
        this.status = status;
    }

    void display() {
        System.out.println("Company: " + company);
        System.out.println("Role: " + role);
        System.out.println("Status: " + status);
        System.out.println("------------------------");
    }
}

public class Job_Application_Tracker {

    static ArrayList<JobApplication> applications = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== Job Application Tracker ===");
            System.out.println("1. Add Application");
            System.out.println("2. View Applications");
            System.out.println("3. Search Application");
            System.out.println("4. Update Status");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addApplication();
                    break;

                case 2:
                    viewApplications();
                    break;

                case 3:
                    searchApplication();
                    break;

                case 4:
                    updateStatus();
                    break;

                case 5:
                    System.out.println("Thank you for using the tracker!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }

    static void addApplication() {
        System.out.print("Enter company name: ");
        String company = sc.nextLine();

        System.out.print("Enter job role: ");
        String role = sc.nextLine();

        System.out.print("Enter application status: ");
        String status = sc.nextLine();

        applications.add(new JobApplication(company, role, status));

        System.out.println("Application added successfully!");
    }

    static void viewApplications() {
        if (applications.isEmpty()) {
            System.out.println("No applications found.");
            return;
        }

        for (JobApplication app : applications) {
            app.display();
        }
    }

    static void searchApplication() {
        System.out.print("Enter company name to search: ");
        String company = sc.nextLine();

        boolean found = false;

        for (JobApplication app : applications) {
            if (app.company.equalsIgnoreCase(company)) {
                app.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Application not found.");
        }
    }

    static void updateStatus() {
        System.out.print("Enter company name: ");
        String company = sc.nextLine();

        for (JobApplication app : applications) {
            if (app.company.equalsIgnoreCase(company)) {
                System.out.print("Enter new status: ");
                app.status = sc.nextLine();

                System.out.println("Status updated successfully!");
                return;
            }
        }

        System.out.println("Application not found.");
    }
}