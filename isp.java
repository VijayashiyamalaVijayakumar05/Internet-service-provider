import java.util.*;

class User {
    String name, email, plan;
    double billAmount;

    User(String name, String email, String plan, double billAmount) {
        this.name = name;
        this.email = email;
        this.plan = plan;
        this.billAmount = billAmount;
    }

    void displayUser() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Plan: " + plan);
        System.out.println("Bill Amount:"+ billAmount);
       
    }
}

class Plan {
    String planName;
    double speed; // in Mbps
    double price; // per month

    Plan(String planName, double speed, double price) {
        this.planName = planName;
        this.speed = speed;
        this.price = price;
    }

    void showPlan() {
        System.out.println("Plan: " + planName + " | Speed: " + speed + " Mbps | Price: ₹" + price);
    }
}

class InternetServiceProvider {
    Scanner sc = new Scanner(System.in);
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Plan> plans = new ArrayList<>();

    InternetServiceProvider() {
        // Default plans
        plans.add(new Plan("Basic", 50, 499));
        plans.add(new Plan("Standard", 100, 799));
        plans.add(new Plan("Premium", 200, 1199));
    }

    void addUser() {
        System.out.print("Enter User Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("\nAvailable Plans:");
        for (int i = 0; i < plans.size(); i++) {
            System.out.print((i + 1) + ". ");
            plans.get(i).showPlan();
        }
        System.out.print("Choose Plan (1-" + plans.size() + "): ");
        int choice = sc.nextInt(); sc.nextLine();

        Plan selectedPlan = plans.get(choice - 1);
        users.add(new User(name, email, selectedPlan.planName, selectedPlan.price));
        System.out.println("User plan added successfully!\n");
    }

    void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }
        System.out.println("\n--- User List ---");
        for (User u : users) {
            u.displayUser();
        }
    }

    void viewPlans() {
        System.out.println("\n--- Available Plans ---");
        for (Plan p : plans) {
            p.showPlan();
        }
    }

    void generateBill() {
        System.out.print("Enter Email to Generate Bill: ");
        String email = sc.nextLine();
        boolean found = false;
        for (User u : users) {
            if (u.email.equalsIgnoreCase(email)) {
                System.out.println("\n--- Bill Details ---");
                System.out.println("Customer: " + u.name);
                System.out.println("Email: " + u.email);
                System.out.println("Plan: " + u.plan);
                System.out.println("Total Amount: " + u.billAmount);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("User not found!");
    }

    void menu() {
        while (true) {
            System.out.println("\n====== Internet Service Provider System ======");
            System.out.println("1. View Plans");
            System.out.println("2. Add User");
            System.out.println("3. View Users");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1 -> viewPlans();
                case 2 -> addUser();
                case 3 -> viewUsers();
                case 4 -> generateBill();
                case 5 -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    public static void main(String[] args) {
        InternetServiceProvider isp = new InternetServiceProvider();
        isp.menu();
    }
}
