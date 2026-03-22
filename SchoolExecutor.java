class SchoolExecutor {

    public static void main(String[] schoolData) {
        HighSchool school = new HighSchool();
        school.admitStudents(300);
        school.removeStudents(25);
        System.out.println(school.getTotalStudents());
    }
}