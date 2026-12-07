
import java.util.Scanner;

// Parent class
class Course {

    private int courseId;
    private String courseName;
    private double courseFee;

    // Constructor
    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getCourseFee() {
        return courseFee;
    }

    // Calculate final fee
    public double calculateFinalFee() {
        return courseFee;
    }

    // Display course details
    public void displayDetails() {
        System.out.println("Course ID   : " + courseId);
        System.out.println("Course Name : " + courseName);
        System.out.println("Course Fee  : Rs." + courseFee);
    }
}

// Child class 1
class OnlineCourse extends Course {

    private String platformName;
    private int duration;

    // Constructor
    OnlineCourse(int id, String name, double fee,
                 String platformName, int duration) {

        super(id, name, fee);

        this.platformName = platformName;
        this.duration = duration;
    }

    // Method overriding
    @Override
    public double calculateFinalFee() {
        return getCourseFee() + (getCourseFee() * 10 / 100);
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- ONLINE COURSE DETAILS -----");

        super.displayDetails();

        System.out.println("Platform    : " + platformName);
        System.out.println("Duration    : " + duration + " months");
        System.out.println("Final Fee   : Rs." + calculateFinalFee());
    }
}

// Child class 2
class OfflineCourse extends Course {

    private String classroomLocation;
    private String batchTiming;

    // Constructor
    OfflineCourse(int id, String name, double fee,
                  String classroomLocation, String batchTiming) {

        super(id, name, fee);

        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    // Method overriding
    @Override
    public double calculateFinalFee() {
        return getCourseFee() + 2000;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- OFFLINE COURSE DETAILS -----");

        super.displayDetails();

        System.out.println("Location    : " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
        System.out.println("Final Fee   : Rs." + calculateFinalFee());
    }
}

// Main class
public class OnlineCourseManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Course[] courses = new Course[2];

        // Online course input
        System.out.println("Enter Online Course Details");

        System.out.print("Course ID: ");
        int onlineId = sc.nextInt();
        sc.nextLine();

        System.out.print("Course Name: ");
        String onlineName = sc.nextLine();

        System.out.print("Course Fee: ");
        double onlineFee = sc.nextDouble();
        sc.nextLine();

        System.out.print("Platform Name: ");
        String platform = sc.nextLine();

        System.out.print("Duration (months): ");
        int duration = sc.nextInt();

        courses[0] = new OnlineCourse(
            onlineId, onlineName, onlineFee, platform, duration
        );

        // Offline course input
        System.out.println("\nEnter Offline Course Details");

        System.out.print("Course ID: ");
        int offlineId = sc.nextInt();
        sc.nextLine();

        System.out.print("Course Name: ");
        String offlineName = sc.nextLine();

        System.out.print("Course Fee: ");
        double offlineFee = sc.nextDouble();
        sc.nextLine();

        System.out.print("Classroom Location: ");
        String location = sc.nextLine();

        System.out.print("Batch Timing: ");
        String timing = sc.nextLine();

        courses[1] = new OfflineCourse(
            offlineId, offlineName, offlineFee, location, timing
        );

        // Display all course details
        System.out.println("\n========== COURSE REPORT ==========");

        for (int i = 0; i < courses.length; i++) {
            courses[i].displayDetails();
        }

        sc.close();
    }
}
