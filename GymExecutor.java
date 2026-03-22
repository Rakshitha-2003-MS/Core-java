class GymExecutor {

    public static void main(String[] gymData) {
        FitnessCenter gym = new FitnessCenter();
        gym.joinMembers(75);
        gym.cancelMembership(20);
        System.out.println(gym.getActiveMembers());
    }
}