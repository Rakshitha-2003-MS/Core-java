class StateExecutor {
    public static void main(String[] args) {
        State state = new State();

        state.addHighway("NH44");
        state.addHighway("NH48");
        state.addHighway("NH66");
        state.addHighway("NH75");
        state.addHighway("NH-17");
        state.addHighway("NH-4");
        state.addHighway("NH-10");
        state.addHighway("NH-27");
        state.addHighway("NH-544");

        state.getHighwayNames();
    }
}
