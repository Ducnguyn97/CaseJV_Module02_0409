public abstract class Employee implements CaculateSalary {
    protected String ID;
    protected String name;
    protected double baseSalary;
    protected double coefficient;
    protected double bonus;

    public Employee(){};

    public Employee(String ID, String name, double coefficient, double bonus) {
        this.ID = ID;
        this.name = name;
        this.baseSalary = 2000000;
        this.coefficient = coefficient;
        this.bonus = bonus;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(double coefficient) {
            this.coefficient = coefficient;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    @Override
    public double caculateSalary() {
        return baseSalary*coefficient + bonus;
    }
    public abstract void validate() throws Exception;
}
