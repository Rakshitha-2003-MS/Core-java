class Gym {

    int activeMembers;

    public int getActiveMembers() {
        return activeMembers;
    }

    public void joinMembers(int membersJoined) {
        activeMembers = activeMembers + membersJoined;
    }

    public void cancelMembership(int membersLeft) {
        activeMembers = activeMembers - membersLeft;
    }
}