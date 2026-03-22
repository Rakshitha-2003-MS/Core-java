class GameExecutor {

    public static void main(String[] play) {
        CricketGame game = new CricketGame();
        game.increaseScore(100);
        game.decreaseScore(20);
        System.out.println(game.getPlayerScore());
    }
}