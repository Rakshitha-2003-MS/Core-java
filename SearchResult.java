class SearchResult{

	private int resultId;
	private String title;
	private String url;
	private String description;
	private String category;
	private String source;
	private String language;
	
	public SearchResult(){
		
	}
	
	public void setResultId(int resultId){
		this.resultId = resultId;
	}
	public int getResultId(){
		return this.resultId;
	}
	
	public void setTitle(String title){
		this.title = title;
	}
	public String getTitle(){
		return this.title;
	}
	
	public void setUrl(String url){
		this.url = url;
	}
	public String getUrl(){
		return this.url;
	}
	
	public void setDescription(String description){
		this.description = description;
	}
	public String getDescription(){
		return this.description;
	}
	
	public void setCategory(String category){
		this.category = category;
	}
	public String getCategory(){
		return this.category;
	}
	
	public void setSource(String source){
		this.source = source;
	}
	public String getSource(){
		return this.source;
	}
	
	public void setLanguage(String language){
		this.language = language;
	}
	public String getLanguage(){
		return this.language;
	}
}