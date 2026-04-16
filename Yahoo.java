class Yahoo{
    
	NewsArticle articles[] = new NewsArticle[19];
	int index;
	
	public boolean addArticle(NewsArticle newsArticle){
		boolean isArticleAdded = false;
		
		boolean isAidValid = false;
		boolean isHeadlineValid = false;
		boolean isSourceValid = false;
		boolean isCategoryValid = false;
		boolean isSummaryValid = false;
		boolean isDateValid = false;
		boolean isAuthorValid = false;
		
		int aId = newsArticle.getArticleId();
		if(aId > 0){
			isAidValid = true;
		}
		
		String headline = newsArticle.getHeadline();
		if(headline != null && !headline.isEmpty()){
			isHeadlineValid = true;
		}else{
			System.out.println("Headline not valid");
		}
		
		String source = newsArticle.getSource();
		if(source != null && !source.isEmpty()){
			isSourceValid = true;
		}else{
			System.out.println("Source not valid");
		}
		
		String category = newsArticle.getCategory();
		if(category != null && !category.isEmpty()){
			isCategoryValid = true;
		}else{
			System.out.println("Category not valid");
		}
		
		String summary = newsArticle.getSummary();
		if(summary != null && !summary.isEmpty()){
			isSummaryValid = true;
		}else{
			System.out.println("Summary not valid");
		}
		
		String date = newsArticle.getPublishDate();
		if(date != null && !date.isEmpty()){
			isDateValid = true;
		}else{
			System.out.println("Publish date not valid");
		}
		
		String author = newsArticle.getAuthor();
		if(author != null && !author.isEmpty()){
			isAuthorValid = true;
		}else{
			System.out.println("Author not valid");
		}
		
		if(isAidValid == true && isHeadlineValid == true && isSourceValid == true && isCategoryValid == true && isSummaryValid == true && isDateValid == true && isAuthorValid == true){
			this.articles[index++] = newsArticle;
			isArticleAdded = true;
		}
		
		return isArticleAdded;
	}
	
	public void getArticleDetails(){
		
		System.out.println("Fetching News Articles...........");
		
		for(NewsArticle newsArticle : articles){
			if(newsArticle != null){
				System.out.println("------------------------------------------");
				System.out.println("The Article ID is : " + newsArticle.getArticleId());
				System.out.println("The Headline is : " + newsArticle.getHeadline());
				System.out.println("The Source is : " + newsArticle.getSource());
				System.out.println("The Category is : " + newsArticle.getCategory());
				System.out.println("The Summary is : " + newsArticle.getSummary());
				System.out.println("The Publish Date is : " + newsArticle.getPublishDate());
				System.out.println("The Author is : " + newsArticle.getAuthor());
				System.out.println("------------------------------------------");
			}
		}
	}
}