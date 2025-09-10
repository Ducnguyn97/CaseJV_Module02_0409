public class EmployeeLv2 extends Employee {
    public EmployeeLv2() {}

    public EmployeeLv2(String ID, String name, double coefficient, double bonus) {
        super(ID, name, coefficient, bonus);
    }
    public static Employee fromString(String line){
        String[] parts = line.replace("EmployeeLv2{", "")
                .replace("}", "")
                .split(",");
        String ID = parts[0].split("=")[1];
        String name = parts[1].split("=")[1];
        double coefficient = Double.parseDouble(parts[3].split("=")[1]);
        double bonus = Double.parseDouble(parts[4].split("=")[1]);
        return new EmployeeLv2(ID, name, coefficient, bonus);
    }
    @Override
    public double caculateSalary() {
        return getBaseSalary()*getCoefficient()+getBonus();
    }

    @Override
    public void validate() throws Exception {
        if(!ID.matches("^E2-\\d{3,}$")){
            throw new Exception("Invalid Employee ID (format must be E2-xxx)");
        }
        if(name == null || name.trim().isEmpty()){
            throw new Exception("Plaese enter a valid name");
        }
        if(coefficient < 1.88 || coefficient > 2.5){
            throw new Exception("Coefficient must be between 1.88 and 2.5");
        }
        if(bonus< 0 ){
            throw new Exception("Bonus must be positive");
        }

    }


    @Override
    public String toString() {
        return "EmployeeLv2{" +
                "ID=" + getID() +
                ", name=" + getName() +
                ", baseSalary=" + getBaseSalary() +
                ", coefficient=" + getCoefficient() +
                ", bonus=" + getBonus() +
                ", Total=" + caculateSalary() +
                '}';
    }

}
