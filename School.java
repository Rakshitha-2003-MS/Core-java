class School {

    int totalStudents;

    public int getTotalStudents() {
        return totalStudents;
    }

    public void admitStudents(int studentsAdmitted) {
        totalStudents = totalStudents + studentsAdmitted;
    }

    public void removeStudents(int studentsRemoved) {
        totalStudents = totalStudents - studentsRemoved;
    }
}