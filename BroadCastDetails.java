class BroadCastDetails {

    private int broadcastId;
    private String channelName;
    private String programName;
    private String category;        
    private String startTime;
    private String duration;        
    private boolean isLive;

    public void setBroadcastId(int broadcastId) {
        this.broadcastId = broadcastId;
    }

    public int getBroadcastId() {
        return this.broadcastId;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public String getProgramName() {
        return this.programName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return this.category;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDuration() {
        return this.duration;
    }

    public void setLive(boolean live) {
        this.isLive = live;
    }

    public boolean isLive() {
        return this.isLive;
    }
}