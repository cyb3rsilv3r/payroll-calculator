import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


public class Employee {
    private int employeeID;
    private String name;
    private double hoursWorked;
    private double payRate;
    // regionGetter
    public int getEmployeeID() {
        return employeeID;
    }

    public String getName() {
        return name;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }

    public Employee (int employeeID, String name, double hoursWorked, double payRate) throws FileNotFoundException {
        this.employeeID = employeeID;
        this.payRate = payRate;
        this.hoursWorked = hoursWorked;
        this.name = name;

    }

    public double getGrossPay (){
        return (hoursWorked * payRate);
    }
    //endregion send


    public static void main(String[] args) throws IOException {
        BufferedReader reader = null;
        //System.out.println(new java.io.File(".").getAbsolutePath());
        String line;

        try {
            reader = new BufferedReader(new FileReader("employees.csv"));
            line = reader.readLine();
            while ((line = reader.readLine()) != null )
            {
            System.out.println(line);
                reader.close();

                String[] parts = line.split("\\|");
               int employeeId = Integer.parseInt(parts[0]);
               String name = parts[1];
               double hoursWorked = Double.parseDouble(parts[2]);
               double payRate = Double.parseDouble(parts[3]);

               Employee employee= new Employee(employeeId,name,hoursWorked,payRate);

                System.out.printf("id: %d | name: %s | gross pay: $%.2f%n",
                        employee.getEmployeeID(),
                        employee.getName(),
                        employee.getGrossPay());

        }

    } catch (Exception e) {
            System.out.println("File not found");
        }
        }






}
