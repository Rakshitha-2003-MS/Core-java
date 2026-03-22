class EmployeeExecutor {

    public static void main(String[] job) {
        Developer developer = new Developer();
        developer.addSalary(50000);
        developer.deductSalary(5000);
        System.out.println(developer.getSalary());
    }
}