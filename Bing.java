class Bing{
    
	BingResult results[] = new BingResult[19];
	int index;
	
	public boolean addSearchResult(BingResult bingResult){
		boolean isResultAdded = false;
		
		boolean isRidValid = false;
		boolean isTitleValid = false;
		boolean isUrlValid = false;
		boolean isSnippetValid = false;
		boolean isCategoryValid = false;
		boolean isSourceValid = false;
		boolean isRegionValid = false;
		
		int rId = bingResult.getResultId();
		if(rId > 0){
			isRidValid = true;
		}
		
		String title = bingResult.getTitle();
		if(title != null && !title.isEmpty()){
			isTitleValid = true;
		}else{
			System.out.println("Title not valid");
		}
		
		String url = bingResult.getUrl();
		if(url != null && !url.isEmpty()){
			isUrlValid = true;
		}else{
			System.out.println("URL not valid");
		}
		
		String snippet = bingResult.getSnippet();
		if(snippet != null && !snippet.isEmpty()){
			isSnippetValid = true;
		}else{
			System.out.println("Snippet not valid");
		}
		
		String category = bingResult.getCategory();
		if(category != null && !category.isEmpty()){
			isCategoryValid = true;
		}else{
			System.out.println("Category not valid");
		}
		
		String source = bingResult.getSource();
		if(source != null && !source.isEmpty()){
			isSourceValid = true;
		}else{
			System.out.println("Source not valid");
		}
		
		String region = bingResult.getRegion();
		if(region != null && !region.isEmpty()){
			isRegionValid = true;
		}else{
			System.out.println("Region not valid");
		}
		
		if(isRidValid == true && isTitleValid == true && isUrlValid == true && isSnippetValid == true && 
		   isCategoryValid == true && isSourceValid == true && isRegionValid == true){
			this.results[index++] = bingResult;
			isResultAdded = true;
		}
		
		return isResultAdded;
	}
	
	public void getSearchResults(){
    
		System.out.println("Fetching Bing Search Results...........");
    
		for(BingResult bingResult : results){
			if(bingResult != null){
				System.out.println("------------------------------------------");
				System.out.println("Result id is : " + bingResult.getResultId());
				System.out.println("Title is : " + bingResult.getTitle());
				System.out.println("URL is : " + bingResult.getUrl());
				System.out.println("Snippet is : " + bingResult.getSnippet());
				System.out.println("Category is : " + bingResult.getCategory());
				System.out.println("Source is : " + bingResult.getSource());
				System.out.println("Region is : " + bingResult.getRegion());
				System.out.println("------------------------------------------");
			}
		}
	}
}