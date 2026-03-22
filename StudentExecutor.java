class StudentExecutor {

    public static void main(String[] degree) {
        EngineeringStudent student = new EngineeringStudent();
        student.addMarks(90);
        student.reduceMarks(10);
        System.out.println(student.getTotalMarks());
    }
}