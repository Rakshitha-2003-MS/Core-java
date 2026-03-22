class Game {

    int playerScore;

    public int getPlayerScore() {
        return playerScore;
    }

    public void increaseScore(int scoreAdded) {
        playerScore = playerScore + scoreAdded;
    }

    public void decreaseScore(int scoreLost) {
        playerScore = playerScore - scoreLost;
    }
}