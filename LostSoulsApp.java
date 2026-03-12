import java.util.*;

class User {

    String name;
    String email;
    String password;

    String phone;
    int age;
    String city;
    String state;
    String role;

    User(String name,String email,String password){
        this.name=name;
        this.email=email;
        this.password=password;
    }
}

class CaseReport{

    int id;
    String name;
    int age;
    String gender;
    String location;
    String status;

    CaseReport(int id,String name,int age,String gender,String location,String status){
        this.id=id;
        this.name=name;
        this.age=age;
        this.gender=gender;
        this.location=location;
        this.status=status;
    }
}

public class LostSoulsApp {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<CaseReport> cases = new ArrayList<>();

    static User currentUser = null;
    static int caseCounter = 1;

    public static void main(String[] args) {

        while(true){

            System.out.println("\n===== LOST SOULS PLATFORM =====");
            System.out.println("1. Signup");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    signup();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);
            }
        }
    }

    static void signup(){

        System.out.println("\n--- Signup ---");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        users.add(new User(name,email,password));

        System.out.println("Signup Successful!");
    }

    static void login(){

        System.out.println("\n--- Login ---");

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        for(User u : users){

            if(u.email.equals(email) && u.password.equals(password)){

                currentUser = u;
                System.out.println("Login Successful!");

                dashboard();
                return;
            }
        }

        System.out.println("Invalid Login");
    }

    static void dashboard(){

        while(true){

            System.out.println("\n===== DASHBOARD =====");
            System.out.println("Welcome " + currentUser.name);
            System.out.println("1. Complete Profile");
            System.out.println("2. Report Missing Person");
            System.out.println("3. Report Found Person");
            System.out.println("4. View All Cases");
            System.out.println("5. Search Case");
            System.out.println("6. Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    profileSetup();
                    break;

                case 2:
                    reportMissing();
                    break;

                case 3:
                    reportFound();
                    break;

                case 4:
                    viewCases();
                    break;

                case 5:
                    searchCases();
                    break;

                case 6:
                    currentUser = null;
                    return;
            }
        }
    }

    static void profileSetup(){

        System.out.println("\n--- Profile Setup ---");

        System.out.print("Phone: ");
        currentUser.phone = sc.nextLine();

        System.out.print("Age: ");
        currentUser.age = sc.nextInt();
        sc.nextLine();

        System.out.print("City: ");
        currentUser.city = sc.nextLine();

        System.out.print("State: ");
        currentUser.state = sc.nextLine();

        System.out.print("Role (User / Volunteer / NGO): ");
        currentUser.role = sc.nextLine();

        System.out.println("Profile Completed!");
    }

    static void reportMissing(){

        System.out.println("\n--- Report Missing Person ---");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Last Known Location: ");
        String location = sc.nextLine();

        cases.add(new CaseReport(caseCounter++,name,age,gender,location,"Missing"));

        System.out.println("Missing Case Submitted!");
    }

    static void reportFound(){

        System.out.println("\n--- Report Found Person ---");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Found Location: ");
        String location = sc.nextLine();

        cases.add(new CaseReport(caseCounter++,name,age,gender,location,"Found"));

        System.out.println("Found Case Submitted!");
    }

    static void viewCases(){

        System.out.println("\n===== CASE DIRECTORY =====");

        if(cases.isEmpty()){
            System.out.println("No cases reported yet.");
            return;
        }

        for(CaseReport c : cases){

            System.out.println("\nCase ID: " + c.id);
            System.out.println("Name: " + c.name);
            System.out.println("Age: " + c.age);
            System.out.println("Gender: " + c.gender);
            System.out.println("Location: " + c.location);
            System.out.println("Status: " + c.status);
        }
    }

    static void searchCases(){

        System.out.print("\nEnter name to search: ");
        String name = sc.nextLine().toLowerCase();

        boolean found = false;

        for(CaseReport c : cases){

            if(c.name.toLowerCase().contains(name)){

                System.out.println("\nCase Found");
                System.out.println("ID: " + c.id);
                System.out.println("Name: " + c.name);
                System.out.println("Location: " + c.location);
                System.out.println("Status: " + c.status);

                found = true;
            }
        }

        if(!found)
            System.out.println("No case found.");
    }
}
