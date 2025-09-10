import java.util.Scanner;

public class Main {

    public static boolean isRunning = true;
    public static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        PersonnelManagement personnelManagement = new PersonnelManagement();
        int choice ;
        while(isRunning){
            System.out.println("<<++System Management Employee++>>");
            System.out.println("++++++++++++++++++++++++++++++++++");
            System.out.println("|1. Add Employee                 |");
            System.out.println("|2. Update Employee(by ID)       |");
            System.out.println("|3. Delete Employee              |");
            System.out.println("|4. Find Employee(by Name)       |");
            System.out.println("|5. Show List Employee           |");
            System.out.println("|0. Exit program                 |");
            System.out.println("++++++++++++++++++++++++++++++++++");
            try{
                choice = Integer.parseInt(scanner.nextLine());
                controlMenu(choice,personnelManagement);
            } catch(Exception e){
                System.out.println("Error " + e.getMessage());
            }
        }
    }
    public static void controlMenu(int choice, PersonnelManagement personnelManagement){
        if(choice < 0 || choice > 5){
            System.out.println("please enter choice 1 - 5: ");
        }else{
            switch (choice){
                case 1 -> personnelManagement.addEmployee();
                case 2 ->{
                    System.out.println("Enter employee ID: ");
                    String updateID = scanner.nextLine();
                    System.out.println("Enter coefficient update: ");
                    double updateCoefficient = Double.parseDouble(scanner.nextLine());
                    personnelManagement.UpdateEmployee(updateID, updateCoefficient);
                }
                case 3 -> {
                    System.out.println("Enter employee ID: ");
                    String deleteID = scanner.nextLine();
                    personnelManagement.deleteEmployee(deleteID);
                }
                case 4 ->{
                    System.out.println("Enter employee Name: ");
                    String findName = scanner.nextLine();
                    personnelManagement.findEmployee(findName);
                }
                case 5 -> personnelManagement.showListEmployee();
                case 0 -> {
                    System.out.println("Exitting.......");
                    isRunning = false ;
                }
            }
        }
    }
}