public class Manager extends Employee implements CaculateSalary{
    private double responsibility;

    public Manager() {}
    public Manager(String ID, String name, double coefficient,
                   double bonus, double responsibility) {
        super(ID, name, coefficient, bonus);
        this.responsibility = responsibility;
    }
    public static Employee fromString(String line) {
        String[] parts = line.replace("Manager{", "")
                .replace("}", "")
                .split(",");
        String ID = parts[0].split("=")[1];
        String name = parts[1].split("=")[1];
        double coefficient = Double.parseDouble(parts[3].split("=")[1]);
        double bonus = Double.parseDouble(parts[4].split("=")[1]);
        double responsibility = Double.parseDouble(parts[5].split("=")[1]);
        return new Manager(ID,name,coefficient,bonus,responsibility);
    }
    @Override
    public double caculateSalary() {
        return getBaseSalary()*getCoefficient() + responsibility+ getBonus();
    }

    @Override
    public void validate() throws Exception {
        if(!ID.matches("^M1-\\d{3,}$")){
            throw new Exception("Invalid Employee ID (must be M1-XXX)");
        }
        if(name == null || name.trim().isEmpty()){
            throw new Exception("Plaese enter a valid name");
        }
        if(coefficient < 2.5 || coefficient > 4.5){
            throw new Exception("Coefficient must be between 2.5 and 4.5");
        }
        if(bonus< 0 ){
            throw new Exception("Bonus must be positive");
        }
        if(responsibility < 0 ){
            throw new Exception("Responsibility must be positive");
        }
    }

    @Override
    public String toString() {
        return "Manager{" +
                "ID=" + getID() +
                ", name=" + getName() +
                ", baseSalary=" + getBaseSalary() +
                ", coefficient=" + getCoefficient() +
                ", bonus=" + getBonus() +
                ", responsibility=" + responsibility +
                ", Total=" + caculateSalary() +
                '}';
    }
}
