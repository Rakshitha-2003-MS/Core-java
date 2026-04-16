class BingResult{

	private int resultId;
	private String title;
	private String url;
	private String snippet;
	private String category;
	private String source;
	private String region;
	
	public BingResult(){
		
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
	
	public void setSnippet(String snippet){
		this.snippet = snippet;
	}
	public String getSnippet(){
		return this.snippet;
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
	
	public void setRegion(String region){
		this.region = region;
	}
	public String getRegion(){
		return this.region;
	}
}