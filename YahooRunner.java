class YahooRunner{
     
	 public static void main(String[] news){
	    System.out.println("----Main Started----");
		 
		Yahoo yahoo = new Yahoo();
		 
		NewsArticle firstArticle = new NewsArticle();
		firstArticle.setArticleId(1);
		firstArticle.setHeadline("Stock Market Hits Record High");
		firstArticle.setSource("Yahoo Finance");
		firstArticle.setCategory("Finance");
		firstArticle.setSummary("Major indices reach new peaks amid tech rally");
		firstArticle.setPublishDate("2026-04-07");
		firstArticle.setAuthor("John Carter");
		boolean firstAdded = yahoo.addArticle(firstArticle);
		System.out.println(firstAdded);

		NewsArticle secondArticle = new NewsArticle();
		secondArticle.setArticleId(2);
		secondArticle.setHeadline("IPL Match Preview: RCB vs CSK");
		secondArticle.setSource("Yahoo Sports");
		secondArticle.setCategory("Sports");
		secondArticle.setSummary("Royal Challengers Bangalore face Chennai Super Kings");
		secondArticle.setPublishDate("2026-04-07");
		secondArticle.setAuthor("Sports Desk");
		boolean secondAdded = yahoo.addArticle(secondArticle);
		System.out.println(secondAdded);

		NewsArticle thirdArticle = new NewsArticle();
		thirdArticle.setArticleId(3);
		thirdArticle.setHeadline("New iPhone Launch Rumors");
		thirdArticle.setSource("Yahoo Tech");
		thirdArticle.setCategory("Technology");
		thirdArticle.setSummary("Apple expected to unveil iPhone 18 series next month");
		thirdArticle.setPublishDate("2026-04-07");
		thirdArticle.setAuthor("Tech Editor");
		boolean thirdAdded = yahoo.addArticle(thirdArticle);
		System.out.println(thirdAdded);

		NewsArticle fourthArticle = new NewsArticle();
		fourthArticle.setArticleId(4);
		fourthArticle.setHeadline("Weather Alert: Heavy Rains Expected");
		fourthArticle.setSource("Yahoo Weather");
		fourthArticle.setCategory("Weather");
		fourthArticle.setSummary("IMD issues red alert for multiple states");
		fourthArticle.setPublishDate("2026-04-07");
		fourthArticle.setAuthor("Weather Team");
		boolean fourthAdded = yahoo.addArticle(fourthArticle);
		System.out.println(fourthAdded);

		NewsArticle fifthArticle = new NewsArticle();
		fifthArticle.setArticleId(5);
		fifthArticle.setHeadline("Celebrity Wedding Updates");
		fifthArticle.setSource("Yahoo Entertainment");
		fifthArticle.setCategory("Entertainment");
		fifthArticle.setSummary("Bollywood stars attend high-profile marriage ceremony");
		fifthArticle.setPublishDate("2026-04-07");
		fifthArticle.setAuthor("Celeb News");
		boolean fifthAdded = yahoo.addArticle(fifthArticle);
		System.out.println(fifthAdded);

		NewsArticle sixthArticle = new NewsArticle();
		sixthArticle.setArticleId(6);
		sixthArticle.setHeadline("Bitcoin Price Surge");
		sixthArticle.setSource("Yahoo Finance");
		sixthArticle.setCategory("Cryptocurrency");
		sixthArticle.setSummary("BTC crosses $85,000 mark amid market rally");
		sixthArticle.setPublishDate("2026-04-07");
		sixthArticle.setAuthor("Crypto Analyst");
		boolean sixthAdded = yahoo.addArticle(sixthArticle);
		System.out.println(sixthAdded);

		NewsArticle seventhArticle = new NewsArticle();
		seventhArticle.setArticleId(7);
		seventhArticle.setHeadline("ISRO Moon Mission Success");
		seventhArticle.setSource("Yahoo News");
		seventhArticle.setCategory("Science");
		seventhArticle.setSummary("Chandrayaan-4 achieves lunar orbit successfully");
		seventhArticle.setPublishDate("2026-04-07");
		seventhArticle.setAuthor("Science Desk");
		boolean seventhAdded = yahoo.addArticle(seventhArticle);
		System.out.println(seventhAdded);

		NewsArticle eighthArticle = new NewsArticle();
		eighthArticle.setArticleId(8);
		eighthArticle.setHeadline("New Tax Rules Announced");
		eighthArticle.setSource("Yahoo Finance");
		eighthArticle.setCategory("Economy");
		eighthArticle.setSummary("Budget 2026 introduces major tax reforms");
		eighthArticle.setPublishDate("2026-04-07");
		eighthArticle.setAuthor("Finance Editor");
		boolean eighthAdded = yahoo.addArticle(eighthArticle);
		System.out.println(eighthAdded);

		NewsArticle ninthArticle = new NewsArticle();
		ninthArticle.setArticleId(9);
		ninthArticle.setHeadline("Netflix New Releases");
		ninthArticle.setSource("Yahoo Entertainment");
		ninthArticle.setCategory("Movies");
		ninthArticle.setSummary("Top 10 shows and movies streaming this week");
		ninthArticle.setPublishDate("2026-04-07");
		ninthArticle.setAuthor("Streaming Guide");
		boolean ninthAdded = yahoo.addArticle(ninthArticle);
		System.out.println(ninthAdded);

		NewsArticle tenthArticle = new NewsArticle();
		tenthArticle.setArticleId(10);
		tenthArticle.setHeadline("Tesla Stock Analysis");
		tenthArticle.setSource("Yahoo Finance");
		tenthArticle.setCategory("Stocks");
		tenthArticle.setSummary("Elon Musk's EV giant faces market challenges");
		tenthArticle.setPublishDate("2026-04-07");
		tenthArticle.setAuthor("Market Analyst");
		boolean tenthAdded = yahoo.addArticle(tenthArticle);
		System.out.println(tenthAdded);

		NewsArticle eleventhArticle = new NewsArticle();
		eleventhArticle.setArticleId(11);
		eleventhArticle.setHeadline("Fitness Trends 2026");
		eleventhArticle.setSource("Yahoo Life");
		eleventhArticle.setCategory("Health");
		eleventhArticle.setSummary("Top workout routines gaining popularity");
		eleventhArticle.setPublishDate("2026-04-07");
		eleventhArticle.setAuthor("Fitness Expert");
		boolean eleventhAdded = yahoo.addArticle(eleventhArticle);
		System.out.println(eleventhAdded);

		NewsArticle twelfthArticle = new NewsArticle();
		twelfthArticle.setArticleId(12);
		twelfthArticle.setHeadline("Travel Destinations Post-Pandemic");
		twelfthArticle.setSource("Yahoo Travel");
		twelfthArticle.setCategory("Travel");
		twelfthArticle.setSummary("Top 10 places Indians are visiting now");
		twelfthArticle.setPublishDate("2026-04-07");
		twelfthArticle.setAuthor("Travel Writer");
		boolean twelfthAdded = yahoo.addArticle(twelfthArticle);
		System.out.println(twelfthAdded);

		NewsArticle thirteenthArticle = new NewsArticle();
		thirteenthArticle.setArticleId(13);
		thirteenthArticle.setHeadline("AI Revolution in Healthcare");
		thirteenthArticle.setSource("Yahoo Tech");
		thirteenthArticle.setCategory("Technology");
		thirteenthArticle.setSummary("Artificial intelligence transforming medical diagnosis");
		thirteenthArticle.setPublishDate("2026-04-07");
		thirteenthArticle.setAuthor("AI Specialist");
		boolean thirteenthAdded = yahoo.addArticle(thirteenthArticle);
		System.out.println(thirteenthAdded);

		NewsArticle fourteenthArticle = new NewsArticle();
		fourteenthArticle.setArticleId(14);
		fourteenthArticle.setHeadline("Real Madrid vs Barcelona Preview");
		fourteenthArticle.setSource("Yahoo Sports");
		fourteenthArticle.setCategory("Football");
		fourteenthArticle.setSummary("El Clasico returns with high stakes");
		fourteenthArticle.setPublishDate("2026-04-07");
		fourteenthArticle.setAuthor("Football Analyst");
		boolean fourteenthAdded = yahoo.addArticle(fourteenthArticle);
		System.out.println(fourteenthAdded);

		NewsArticle fifteenthArticle = new NewsArticle();
		fifteenthArticle.setArticleId(15);
		fifteenthArticle.setHeadline("Gold Price Update");
		fifteenthArticle.setSource("Yahoo Finance");
		fifteenthArticle.setCategory("Commodities");
		fifteenthArticle.setSummary("Gold hits new all-time high amid global tensions");
		fifteenthArticle.setPublishDate("2026-04-07");
		fifteenthArticle.setAuthor("Commodity Expert");
		boolean fifteenthAdded = yahoo.addArticle(fifteenthArticle);
		System.out.println(fifteenthAdded);

		NewsArticle sixteenthArticle = new NewsArticle();
		sixteenthArticle.setArticleId(16);
		sixteenthArticle.setHeadline("New Electric Vehicle Launches");
		sixteenthArticle.setSource("Yahoo Autos");
		sixteenthArticle.setCategory("Automobiles");
		sixteenthArticle.setSummary("Top EV models launching in India this year");
		sixteenthArticle.setPublishDate("2026-04-07");
		sixteenthArticle.setAuthor("Auto Reviewer");
		boolean sixteenthAdded = yahoo.addArticle(sixteenthArticle);
		System.out.println(sixteenthAdded);

		NewsArticle seventeenthArticle = new NewsArticle();
		seventeenthArticle.setArticleId(17);
		seventeenthArticle.setHeadline("Gadget Reviews Roundup");
		seventeenthArticle.setSource("Yahoo Tech");
		seventeenthArticle.setCategory("Gadgets");
		seventeenthArticle.setSummary("Best smartphones, laptops and wearables reviewed");
		seventeenthArticle.setPublishDate("2026-04-07");
		seventeenthArticle.setAuthor("Gadget Guru");
		boolean seventeenthAdded = yahoo.addArticle(seventeenthArticle);
		System.out.println(seventeenthAdded);

		NewsArticle eighteenthArticle = new NewsArticle();
		eighteenthArticle.setArticleId(18);
		eighteenthArticle.setHeadline("Election Updates Live");
		eighteenthArticle.setSource("Yahoo News");
		eighteenthArticle.setCategory("Politics");
		eighteenthArticle.setSummary("Latest developments from ongoing state elections");
		eighteenthArticle.setPublishDate("2026-04-07");
		eighteenthArticle.setAuthor("Political Desk");
		boolean eighteenthAdded = yahoo.addArticle(eighteenthArticle);
		System.out.println(eighteenthAdded);

		NewsArticle nineteenthArticle = new NewsArticle();
		nineteenthArticle.setArticleId(19);
		nineteenthArticle.setHeadline("Top Recipes for Weekend");
		nineteenthArticle.setSource("Yahoo Food");
		nineteenthArticle.setCategory("Food");
		nineteenthArticle.setSummary("Easy cooking ideas for family gatherings");
		nineteenthArticle.setPublishDate("2026-04-07");
		nineteenthArticle.setAuthor("Chef Special");
		boolean nineteenthAdded = yahoo.addArticle(nineteenthArticle);
		System.out.println(nineteenthAdded);

		yahoo.getArticleDetails();
	
		System.out.println("----Main Ended----");
	 }
}