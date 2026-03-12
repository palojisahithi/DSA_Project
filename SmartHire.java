import java.util.*;

class User {
    String name;
    String email;
    String password;
    String role;

    User(String name,String email,String password,String role){
        this.name=name;
        this.email=email;
        this.password=password;
        this.role=role;
    }
}

class Job{
    int id;
    String title;
    String company;
    String location;

    Job(int id,String title,String company,String location){
        this.id=id;
        this.title=title;
        this.company=company;
        this.location=location;
    }
}

class Application{
    String userEmail;
    int jobId;

    Application(String userEmail,int jobId){
        this.userEmail=userEmail;
        this.jobId=jobId;
    }
}

public class SmartHire {

    static Scanner sc = new Scanner(System.in);

    // DSA Structures
    static HashMap<String,User> users = new HashMap<>();
    static ArrayList<Job> jobs = new ArrayList<>();
    static Queue<Application> applications = new LinkedList<>();
    static Stack<String> activity = new Stack<>();

    static User currentUser = null;

    public static void main(String[] args){

        // Preloaded Jobs
        jobs.add(new Job(1,"Frontend Developer","TechNova","Bangalore"));
        jobs.add(new Job(2,"Backend Developer","CloudSphere","Hyderabad"));
        jobs.add(new Job(3,"Data Scientist","Insight Analytics","Mumbai"));

        while(true){

            System.out.println("\n===== SMARTHIRE PLATFORM =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    // Register
    static void register(){

        System.out.println("\n--- Register ---");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        if(users.containsKey(email)){
            System.out.println("User already exists!");
            return;
        }

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Role (candidate/employer): ");
        String role = sc.nextLine();

        users.put(email,new User(name,email,password,role));

        activity.push(name + " registered");

        System.out.println("Registration successful!");
    }

    // Login
    static void login(){

        System.out.println("\n--- Login ---");

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = users.get(email);

        if(user==null || !user.password.equals(password)){
            System.out.println("Invalid credentials!");
            return;
        }

        currentUser = user;

        activity.push(user.name + " logged in");

        dashboard();
    }

    // Dashboard
    static void dashboard(){

        while(true){

            System.out.println("\n===== DASHBOARD =====");
            System.out.println("Welcome " + currentUser.name);

            System.out.println("1 View Jobs");
            System.out.println("2 Search Job");
            System.out.println("3 Sort Jobs");
            System.out.println("4 Apply Job");
            System.out.println("5 Post Job (Employer)");
            System.out.println("6 View Applications");
            System.out.println("7 Activity History");
            System.out.println("8 Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    viewJobs();
                    break;

                case 2:
                    searchJob();
                    break;

                case 3:
                    sortJobs();
                    break;

                case 4:
                    applyJob();
                    break;

                case 5:
                    postJob();
                    break;

                case 6:
                    viewApplications();
                    break;

                case 7:
                    viewActivity();
                    break;

                case 8:
                    currentUser = null;
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    // View Jobs
    static void viewJobs(){

        System.out.println("\n--- Job List ---");

        for(Job job : jobs){

            System.out.println(job.id+" | "+job.title+" | "+job.company+" | "+job.location);
        }
    }

    // Search Job
    static void searchJob(){

        System.out.print("Enter job title to search: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;

        for(Job job : jobs){

            if(job.title.toLowerCase().contains(keyword)){

                System.out.println(job.id+" | "+job.title+" | "+job.company+" | "+job.location);
                found = true;
            }
        }

        if(!found){
            System.out.println("No matching jobs found.");
        }
    }

    // Sort Jobs (Bubble Sort)
    static void sortJobs(){

        for(int i=0;i<jobs.size()-1;i++){

            for(int j=0;j<jobs.size()-i-1;j++){

                if(jobs.get(j).title.compareTo(jobs.get(j+1).title)>0){

                    Job temp = jobs.get(j);
                    jobs.set(j,jobs.get(j+1));
                    jobs.set(j+1,temp);
                }
            }
        }

        System.out.println("Jobs sorted by title!");
        viewJobs();
    }

    // Apply Job
    static void applyJob(){

        if(!currentUser.role.equals("candidate")){
            System.out.println("Only candidates can apply.");
            return;
        }

        viewJobs();

        System.out.print("Enter Job ID: ");
        int id = sc.nextInt();

        applications.add(new Application(currentUser.email,id));

        activity.push(currentUser.name+" applied for job "+id);

        System.out.println("Application submitted!");
    }

    // Post Job
    static void postJob(){

        if(!currentUser.role.equals("employer")){
            System.out.println("Only employers can post jobs.");
            return;
        }

        System.out.print("Job Title: ");
        String title = sc.nextLine();

        System.out.print("Company: ");
        String company = sc.nextLine();

        System.out.print("Location: ");
        String location = sc.nextLine();

        int id = jobs.size()+1;

        jobs.add(new Job(id,title,company,location));

        activity.push(currentUser.name+" posted job "+title);

        System.out.println("Job posted successfully!");
    }

    // View Applications
    static void viewApplications(){

        System.out.println("\n--- Applications ---");

        for(Application app : applications){

            System.out.println("User: "+app.userEmail+" applied for Job ID: "+app.jobId);
        }
    }

    // Activity History
    static void viewActivity(){

        System.out.println("\n--- Activity History ---");

        for(int i=activity.size()-1;i>=0;i--){

            System.out.println(activity.get(i));
        }
    }
}