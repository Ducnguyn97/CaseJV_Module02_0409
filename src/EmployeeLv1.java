public class EmployeeLv1 extends Employee implements CaculateSalary{

    public EmployeeLv1() {}
    public EmployeeLv1(String ID, String name, double coefficient, double bonus) {
        super(ID, name, coefficient, bonus);
    }
    public static Employee fromString(String line){
        String[] parts = line.replace("EmployeeLv1{", "")
                .replace("}", "")
                .split(",");
        String ID = parts[0].split("=")[1];
        String name = parts[1].split("=")[1];
        double coefficient = Double.parseDouble(parts[3].split("=")[1]);
        double bonus = Double.parseDouble(parts[4].split("=")[1]);
        return new EmployeeLv1(ID, name, coefficient, bonus);
    }
    @Override
    public double caculateSalary() {
        return getBaseSalary()*getCoefficient()+getBonus();
    }
    @Override
    public void validate() throws Exception {
        if(!ID.matches("^E1-\\d{3,}$")){
            throw new Exception("Invalid Employee ID(format must be E1-xxx)");
        }
        if(name == null || name.trim().isEmpty()){
            throw new Exception("Plaese enter a valid name");
        }
        if(coefficient < 1.32 || coefficient > 1.88){
            throw new Exception("Coefficient must be between 1.32 and 1.88");
        }
        if(bonus< 0 ){
            throw new Exception("Bonus must be positive");
        }

    }
    @Override
    public String toString() {
        return "EmployeeLv1{" +
                "ID=" + ID +
                ", name=" + name +
                ", baseSalary=" + baseSalary +
                ", coefficient=" + coefficient +
                ", bonus=" + bonus +
                ", Total=" + caculateSalary() +
                '}';
    }
}
