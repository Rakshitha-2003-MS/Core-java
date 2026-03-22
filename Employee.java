class Employee {

    double salary;

    public double getSalary() {
        return salary;
    }

    public void addSalary(double amount) {
        salary = salary + amount;
    }

    public void deductSalary(double amount) {
        salary = salary - amount;
    }
}