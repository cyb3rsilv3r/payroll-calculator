import java.io.*;


public class Employee {
    private final int employeeID;
    private final String name;
    private final double hoursWorked;
    private final double payRate;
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


        try {
            reader = new BufferedReader(new FileReader("employees.csv"));
            BufferedWriter fileWriter = new BufferedWriter(new FileWriter("payroll.csv") );

            String line;
            String text;

            line = reader.readLine();
            while ((line = reader.readLine()) != null )
            {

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

//                fileWriter.write(
                String writtenFile = employee.getEmployeeID() + "|" +
                        employee.getName() + "|" +
                        String.format("%.2f", employee.getGrossPay());

                fileWriter.write(writtenFile);
                fileWriter.newLine();

                line = reader.readLine();
        }// END OF WHILE LOOP
            fileWriter.close();
            reader.close();
    } catch (Exception e) {
            System.out.println("File not found");
        }

        }//end of try/catch

        } //end of Employee class






