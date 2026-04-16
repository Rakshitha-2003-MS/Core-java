class NewsArticle{

	private int articleId;
	private String headline;
	private String source;
	private String category;
	private String summary;
	private String publishDate;
	private String author;
	
	public NewsArticle(){
		
	}
	
	public void setArticleId(int articleId){
		this.articleId = articleId;
	}
	public int getArticleId(){
		return this.articleId;
	}
	
	public void setHeadline(String headline){
		this.headline = headline;
	}
	public String getHeadline(){
		return this.headline;
	}
	
	public void setSource(String source){
		this.source = source;
	}
	public String getSource(){
		return this.source;
	}
	
	public void setCategory(String category){
		this.category = category;
	}
	public String getCategory(){
		return this.category;
	}
	
	public void setSummary(String summary){
		this.summary = summary;
	}
	public String getSummary(){
		return this.summary;
	}
	
	public void setPublishDate(String publishDate){
		this.publishDate = publishDate;
	}
	public String getPublishDate(){
		return this.publishDate;
	}
	
	public void setAuthor(String author){
		this.author = author;
	}
	public String getAuthor(){
		return this.author;
	}
}