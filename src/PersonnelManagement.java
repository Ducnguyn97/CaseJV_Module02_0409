import java.io.*;
import java.util.*;

public class PersonnelManagement {
    private final Scanner scanner;
    private final List<Employee> employees;
    private final SalaryComparator salaryComparator;
    private final File dataEmployee;

    public PersonnelManagement() {
        employees = new ArrayList<>();
        dataEmployee = new File("D:\\1. Project\\JavaProjects\\CaseJV_Employee_Manager_0409\\Data\\dataEmployee.csv");
        scanner = new Scanner(System.in);
        salaryComparator = new SalaryComparator();
        loadFromFile();
    }
    public Employee getNewEmployee() {
        try{
            System.out.println("Is it Manager? (y/n)");
            String isManager = scanner.nextLine();
            System.out.println("Enter ID: ");
            String ID = scanner.nextLine();
            validateUniqueId(ID);
            System.out.println("Enter name: ");
            String name = scanner.nextLine();
            System.out.println("Enter coefficient:(Manager: 2.5-4.5), (Lv1: 1.32-1.88), (Lv2:1.88-2.5) ");
            double coefficient = Double.parseDouble(scanner.nextLine());
            System.out.println("Enter bonus: ");
            double bonus = Double.parseDouble(scanner.nextLine());
            if(isManager.equalsIgnoreCase("y")){
                System.out.println("Enter responsibility: ");
                double responsibility = Double.parseDouble(scanner.nextLine());
                Employee manager = new Manager(ID, name, coefficient, bonus, responsibility);
                manager.validate();
                return manager;
            }else{
                if(coefficient>1.32 && coefficient <= 1.88 ){
                    Employee employeeLv1 = new EmployeeLv1(ID, name, coefficient, bonus);
                    employeeLv1.validate();
                    return employeeLv1;
                }else if(coefficient > 1.88 && coefficient <= 2.5) {
                    Employee employeeLv2 = new EmployeeLv2(ID, name, coefficient, bonus);
                    employeeLv2.validate();
                    return employeeLv2;
                }else{
                    throw new Exception("If you are an employee, the coefficient is between 1.32 and 2.5");
                }
            }
        }catch (Exception e){
            System.out.println("Error: "+ e.getMessage());
        }
        return null;
    }
    public void addEmployee() {
        Employee newEmployee = getNewEmployee();
        if(newEmployee != null){
            employees.add(newEmployee);
            sortEmployees();
            saveDataToFile();
            System.out.println("Employee added successfully");
        }
    }
    public void UpdateEmployee(String ID, double coefficient) {
        boolean found = false;
       if(employees.isEmpty()){
           System.out.println("There is no employee with this ID");
           return;
       }
        for(Employee employee : employees){
            if(employee.getID().equals(ID)){
                try {
                    employee.setCoefficient(coefficient);
                    employee.validate();
                    saveDataToFile();
                    System.out.println("Employee updated successfully");
                    found = true;
                }catch (Exception e){
                    System.out.println("Error: "+ e.getMessage());
                }
                break;
            }
        }
        if(!found){
            System.out.println("Employee with this ID doesn't exist");
        }
    }
    public void deleteEmployee(String ID) {
        boolean found = false;
        if(employees.isEmpty()){
            System.out.println("There is no employee with this ID");
            return;
        }
        for(int i = 0; i < employees.size(); i++){
            if(employees.get(i).getID().equalsIgnoreCase(ID)){
                System.out.println("Are you sure yet?(y/n)");
                String choose = scanner.nextLine();
                if(choose.equalsIgnoreCase("y")){
                    employees.remove(i);
                    saveDataToFile();
                    showListEmployee();
                    System.out.println("Employee deleted successfully");
                    found = true;
                    return ;
                }else{
                    System.out.println("Delete employee failed!");
                    found = true;
                    return ;
                }
            }
        }
        if(!found){
            System.out.println("Employee with this ID doesn't exist");
        }
    }
    public void showListEmployee() {
        if(employees.isEmpty()){
            System.out.println("There are no employee available");
            return;
        }
        for(Employee employee : employees){
            if(employee != null){
                System.out.println(employee);
            }
        }
    }
    public void findEmployee(String name) {
        boolean found = false;
        if(employees.isEmpty()){
            System.out.println("There are no employee available");
        }
        for(int i = 0; i < employees.size(); i++){
            if(employees.get(i).getName().equalsIgnoreCase(name)){
                found = true;
                System.out.println(employees.get(i).toString());
                return;
            }
        }
        if(!found){
            System.out.println("Employee with this name doesn't exist");
        }
    }
    public void sortEmployees() {
        Collections.sort(employees,salaryComparator);
        System.out.println("Arranged employees in descending salary order.");
    }
    public void saveDataToFile() {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(dataEmployee, false))){
            if(!dataEmployee.exists()){
                throw new FileNotFoundException("File not found: "+ dataEmployee.getAbsolutePath());
            }
            for(Employee employee : employees){
                bw.write(employee.toString());
                bw.newLine();
            }
            System.out.println("Write to file successfully");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void loadFromFile() {
        try(BufferedReader br = new BufferedReader(new FileReader(dataEmployee))){
            String line;
            while((line = br.readLine()) != null){
                Employee employee = null;
                if(line.startsWith("Manager")){
                    employee = Manager.fromString(line);
                }else if(line.startsWith("EmployeeLv1")){
                    employee = EmployeeLv1.fromString(line);
                }else if(line.startsWith("EmployeeLv2")){
                    employee = EmployeeLv2.fromString(line);
                }
                employees.add(employee);
            }
            System.out.println("Load from file successfully");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public void validateUniqueId(String id) throws DuplicateCoefficientException{
        for(Employee employee : employees){
            if(employee.getID().equals(id)){
                throw new DuplicateCoefficientException("ID" + id + " already exists!");
            }
        }
    }
}
