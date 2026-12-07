package Day12;

class Course {
    int courseId;
    String courseName;
    double courseFee;

    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }
}

class OnlineCourse extends Course {
    String platformName;
    int duration;

    OnlineCourse(int courseId, String courseName, double courseFee,
                 String platformName, int duration) {
        super(courseId, courseName, courseFee);
        this.platformName = platformName;
        this.duration = duration;
    }

    double calculateFee() {
        return courseFee + 500;
    }

    void display() {
        System.out.println("\n--- Online Course ---");
        System.out.println("Course ID : " + courseId);
        System.out.println("Course Name : " + courseName);
        System.out.println("Platform : " + platformName);
        System.out.println("Duration : " + duration + " days");
        System.out.println("Final Fee : ₹" + calculateFee());
    }
}

class OfflineCourse extends Course {
    String classroomLocation;
    String batchTiming;

    OfflineCourse(int courseId, String courseName, double courseFee,
                  String classroomLocation, String batchTiming) {
        super(courseId, courseName, courseFee);
        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    double calculateFee() {
        return courseFee + 1000;
    }

    void display() {
        System.out.println("\n--- Offline Course ---");
        System.out.println("Course ID : " + courseId);
        System.out.println("Course Name : " + courseName);
        System.out.println("Location : " + classroomLocation);
        System.out.println("Batch Timing : " + batchTiming);
        System.out.println("Final Fee : ₹" + calculateFee());
    }
}

public class D12T14 {
    public static void main(String[] args) {

        OnlineCourse online =
                new OnlineCourse(101, "Java Full Stack",
                        5000, "Udemy", 60);

        OfflineCourse offline =
                new OfflineCourse(102, "Python",
                        6000, "Hyderabad", "10 AM - 12 PM");

        online.display();
        offline.display();
    }
}