// ISP Practice Exercise — starter code. Contractor is forced to fake paid
// leave and health insurance. Split Employee into focused interfaces instead.
// See README.md in this folder for the full task and requirements.

interface Payable {
    double calculateSalary();
}

interface PaidLeaveEligible {
    void takePaidLeave(int days);
}

interface InsuranceEligible {
    void enrollInHealthInsurance();
}

class Contractor implements Payable {
    @Override
    public double calculateSalary() {
        return 5000.0;
    }
}

class FullTimeEmployee implements Payable, PaidLeaveEligible, InsuranceEligible {
    @Override
    public double calculateSalary() {
        return 7000.0;
    }

    @Override
    public void takePaidLeave(int days) {
        System.out.println("Full-time employee took " + days + " days of paid leave");
    }

    @Override
    public void enrollInHealthInsurance() {
        System.out.println("Full-time employee enrolled in health insurance");
    }
}

public class Starter {
    static void runPayroll(Payable worker) {
        System.out.println("Salary: " + worker.calculateSalary());
    }

    public static void main(String[] args) {
        Contractor contractor = new Contractor();
        FullTimeEmployee fullTime = new FullTimeEmployee();

        runPayroll(contractor);
        runPayroll(fullTime);

        fullTime.takePaidLeave(2);
        fullTime.enrollInHealthInsurance();

    }
}