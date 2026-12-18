abstract class Staff {

    int id;
    String name;
    double salary;

    Staff(int id,
          String name,
          double salary) {

        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();
}

class Doctor extends Staff {

    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id,
           String name,
           double salary,
           String specialization,
           double consultationFee,
           int patientsSeen) {

        super(id, name, salary);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculatePay() {
        return salary +
                (consultationFee * patientsSeen);
    }
}

class Nurse extends Staff {

    String shift;
    int wardNo;

    Nurse(int id,
          String name,
          double salary,
          String shift,
          int wardNo) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNo = wardNo;
    }

    @Override
    double calculatePay() {

        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }

        return salary;
    }
}

class Technician extends Staff {

    String labName;
    int certifications;

    Technician(int id,
               String name,
               double salary,
               String labName,
               int certifications) {

        super(id, name, salary);

        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculatePay() {
        return salary +
                (certifications * 1000);
    }
}

public class Hospital {

    public static void main(String[] args) {

        Staff[] staff = {

                new Doctor(
                        1,
                        "Raj",
                        70000,
                        "Cardiology",
                        500,
                        20),

                new Nurse(
                        2,
                        "Priya",
                        30000,
                        "Night",
                        5),

                new Technician(
                        3,
                        "Arun",
                        25000,
                        "Diagnostic Lab",
                        4)
        };

        System.out.println("PAYROLL REPORT");

        for (Staff s : staff) {

            System.out.println(
                    s.name
                            + " : "
                            + s.calculatePay());
        }
    }
}