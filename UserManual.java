class UserManual {

    private int manualId;
    private String title;
    private String version;
    private String targetAudience;
    private String description;
    private String author;
    private int pageCount;

    public void setManualId(int manualId) {
        this.manualId = manualId;
    }
    public int getManualId() {
        return this.manualId;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return this.title;
    }

    public void setVersion(String version) {
        this.version = version;
    }
    public String getVersion() {
        return this.version;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }
    public String getTargetAudience() {
        return this.targetAudience;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String getDescription() {
        return this.description;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return this.author;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }
    public int getPageCount() {
        return this.pageCount;
    }
}