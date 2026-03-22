class Classroom {

    int occupiedSeats;

    public int getOccupiedSeats() {
        return occupiedSeats;
    }

    public void studentsEntered(int studentsCount) {
        occupiedSeats = occupiedSeats + studentsCount;
    }

    public void studentsLeft(int studentsCount) {
        occupiedSeats = occupiedSeats - studentsCount;
    }
}

