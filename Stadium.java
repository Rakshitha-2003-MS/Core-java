class Stadium {

    int audienceCount;

    public int getAudienceCount() {
        return audienceCount;
    }

    public void allowEntry(int peopleEntered) {
        audienceCount = audienceCount + peopleEntered;
    }

    public void allowExit(int peopleExited) {
        audienceCount = audienceCount - peopleExited;
    }
}