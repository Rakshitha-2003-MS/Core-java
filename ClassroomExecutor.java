class ClassroomExecutor {

    public static void main(String[] classData) {
        EngineeringClassroom classroom = new EngineeringClassroom();
        classroom.studentsEntered(60);
        classroom.studentsLeft(15);
        System.out.println(classroom.getOccupiedSeats());
    }
}