class Google{
    
	SearchResult results[] = new SearchResult[19];
	int index;
	
	public boolean addSearchResult(SearchResult searchResult){
		boolean isResultAdded = false;
		
		boolean isRidValid = false;
		boolean isTitleValid = false;
		boolean isUrlValid = false;
		boolean isDescValid = false;
		boolean isCatValid = false;
		boolean isSourceValid = false;
		boolean isLangValid = false;
		
		int rId = searchResult.getResultId();
		if(rId > 0){
			isRidValid = true;
		}
		
		String title = searchResult.getTitle();
		if(title != null && !title.isEmpty()){
			isTitleValid = true;
		}else{
			System.out.println("Title not valid");
		}
		
		String url = searchResult.getUrl();
		if(url != null && !url.isEmpty()){
			isUrlValid = true;
		}else{
			System.out.println("URL not valid");
		}
		
		String desc = searchResult.getDescription();
		if(desc != null && !desc.isEmpty()){
			isDescValid = true;
		}else{
			System.out.println("Description not valid");
		}
		
		String category = searchResult.getCategory();
		if(category != null && !category.isEmpty()){
			isCatValid = true;
		}else{
			System.out.println("Category not valid");
		}
		
		String source = searchResult.getSource();
		if(source != null && !source.isEmpty()){
			isSourceValid = true;
		}else{
			System.out.println("Source not valid");
		}
		
		String language = searchResult.getLanguage();
		if(language != null && !language.isEmpty()){
			isLangValid = true;
		}else{
			System.out.println("Language not valid");
		}
		
		if(isRidValid == true && isTitleValid == true && isUrlValid == true && isDescValid == true && isCatValid == true && isSourceValid == true && isLangValid == true){
			this.results[index++] = searchResult;
			isResultAdded = true;
		}
		
		return isResultAdded;
	}
	
	public void getSearchResults(){
		
		System.out.println("Fetching Search Results...........");
		
		for(SearchResult searchResult : results){
			if(searchResult != null){
				System.out.println("------------------------------------------");
				System.out.println("Result ID      : " + searchResult.getResultId());
				System.out.println("Title          : " + searchResult.getTitle());
				System.out.println("URL            : " + searchResult.getUrl());
				System.out.println("Description    : " + searchResult.getDescription());
				System.out.println("Category       : " + searchResult.getCategory());
				System.out.println("Source         : " + searchResult.getSource());
				System.out.println("Language       : " + searchResult.getLanguage());
				System.out.println("------------------------------------------");
			}
		}
	}
}