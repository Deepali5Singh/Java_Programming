public class Employee {
  Employee (String employeeName, int employeeID, float salary) {
System.out.println(employeeName);
System.out.println(employeeID);
System.out.println(salary);
float annualSal = 12 * salary;
System.out.println(annualSal);
  }

    public static void main(String[] args){
Employee employee1 = new Employee("Raghav", 1548, 785000.00f);
    }
}