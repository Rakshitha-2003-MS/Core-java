class Restaurant {

    int occupiedTables;

    public int getOccupiedTables() {
        return occupiedTables;
    }

    public void assignTables(int tablesOccupied) {
        occupiedTables = occupiedTables + tablesOccupied;
    }

    public void freeTables(int tablesFreed) {
        occupiedTables = occupiedTables - tablesFreed;
    }
}


