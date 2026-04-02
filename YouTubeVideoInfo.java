class YouTubeVideoInfo {

    private int videoId;
    private String title;
    private String channelName;
    private long views;
    private int durationSeconds;
    private String uploadDate;
    private boolean isLive;

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public int getVideoId() {
        return this.videoId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public void setViews(long views) {
        this.views = views;
    }

    public long getViews() {
        return this.views;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public int getDurationSeconds() {
        return this.durationSeconds;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
    }

    public String getUploadDate() {
        return this.uploadDate;
    }

    public void setLive(boolean live) {
        this.isLive = live;
    }

    public boolean isLive() {
        return this.isLive;
    }
}