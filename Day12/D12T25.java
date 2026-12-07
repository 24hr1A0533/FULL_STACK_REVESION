package Day12;

abstract class LeaveManagement {

    int leaveTaken;

    LeaveManagement(int leaveTaken) {
        this.leaveTaken = leaveTaken;
    }

    abstract void calculateLeaveBalance();

    void displayLeaveDetails() {
        System.out.println("Leave Taken: " + leaveTaken);
    }
}

class PermanentEmployee extends LeaveManagement {

    PermanentEmployee(int leaveTaken) {
        super(leaveTaken);
    }

    @Override
    void calculateLeaveBalance() {
        int remainingLeave = 24 - leaveTaken;
        System.out.println("Permanent Employee");
        System.out.println("Remaining Leave: " + remainingLeave);
    }
}

class ContractEmployee extends LeaveManagement {

    ContractEmployee(int leaveTaken) {
        super(leaveTaken);
    }

    @Override
    void calculateLeaveBalance() {
        int remainingLeave = 12 - leaveTaken;
        System.out.println("Contract Employee");
        System.out.println("Remaining Leave: " + remainingLeave);
    }
}

public class D12T25 {

    public static void main(String[] args) {

        LeaveManagement p = new PermanentEmployee(8);
        LeaveManagement c = new ContractEmployee(5);

        p.displayLeaveDetails();
        p.calculateLeaveBalance();

        System.out.println();

        c.displayLeaveDetails();
        c.calculateLeaveBalance();
    }
}