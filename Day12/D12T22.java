package Day12;

abstract class Attendance {

    abstract void calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Attendance Report");
    }
}

class OfficeAttendance extends Attendance {

    int inTime = 9;
    int outTime = 6;

    @Override
    void calculateWorkingHours() {
        int hours = outTime + 12 - inTime;
        System.out.println("Office Working Hours: " + hours);
    }
}

class RemoteAttendance extends Attendance {

    int loginTime = 10;
    int logoutTime = 7;

    @Override
    void calculateWorkingHours() {
        int hours = logoutTime + 12 - loginTime;
        System.out.println("Remote Working Hours: " + hours);
    }
}

public class D12T22 {

    public static void main(String[] args) {

        Attendance a1 = new OfficeAttendance();
        Attendance a2 = new RemoteAttendance();

        a1.displayAttendance();
        a1.calculateWorkingHours();

        System.out.println();

        a2.displayAttendance();
        a2.calculateWorkingHours();
    }
}