class Student {

    int totalMarks;

    public int getTotalMarks() {
        return totalMarks;
    }

    public void addMarks(int marksScored) {
        totalMarks = totalMarks + marksScored;
    }

    public void reduceMarks(int marksLost) {
        totalMarks = totalMarks - marksLost;
    }
}
