class BingRunner{
     
	public static void main(String[] search){
	    System.out.println("----Main Started----");
		 
		Bing bing = new Bing();
		 
		BingResult firstResult = new BingResult();
		firstResult.setResultId(1);
		firstResult.setTitle("Java Programming Tutorial");
		firstResult.setUrl("https://www.geeksforgeeks.org/java");
		firstResult.setSnippet("Learn Java from basics to advanced concepts");
		firstResult.setCategory("Programming");
		firstResult.setSource("GeeksforGeeks");
		firstResult.setRegion("India");
		boolean firstAdded = bing.addSearchResult(firstResult);
		System.out.println(firstAdded);

		BingResult secondResult = new BingResult();
		secondResult.setResultId(2);
		secondResult.setTitle("Myntra Online Shopping");
		secondResult.setUrl("https://www.myntra.com");
		secondResult.setSnippet("Fashion and lifestyle products for men women kids");
		secondResult.setCategory("Shopping");
		secondResult.setSource("Myntra");
		secondResult.setRegion("India");
		boolean secondAdded = bing.addSearchResult(secondResult);
		System.out.println(secondAdded);

		BingResult thirdResult = new BingResult();
		thirdResult.setResultId(3);
		thirdResult.setTitle("React Official Documentation");
		thirdResult.setUrl("https://react.dev");
		thirdResult.setSnippet("Official React documentation and learning resources");
		thirdResult.setCategory("Web Development");
		thirdResult.setSource("React");
		thirdResult.setRegion("Global");
		boolean thirdAdded = bing.addSearchResult(thirdResult);
		System.out.println(thirdAdded);

		BingResult fourthResult = new BingResult();
		fourthResult.setResultId(4);
		fourthResult.setTitle("Python Data Analysis");
		fourthResult.setUrl("https://pandas.pydata.org");
		fourthResult.setSnippet("Powerful Python library for data analysis");
		fourthResult.setCategory("Data Science");
		fourthResult.setSource("Pandas");
		fourthResult.setRegion("Global");
		boolean fourthAdded = bing.addSearchResult(fourthResult);
		System.out.println(fourthAdded);

		BingResult fifthResult = new BingResult();
		fifthResult.setResultId(5);
		fifthResult.setTitle("Amazon Web Services");
		fifthResult.setUrl("https://aws.amazon.com");
		fifthResult.setSnippet("Cloud computing platform by Amazon");
		fifthResult.setCategory("Cloud");
		fifthResult.setSource("AWS");
		fifthResult.setRegion("Global");
		boolean fifthAdded = bing.addSearchResult(fifthResult);
		System.out.println(fifthAdded);

		BingResult sixthResult = new BingResult();
		sixthResult.setResultId(6);
		sixthResult.setTitle("Docker Container Platform");
		sixthResult.setUrl("https://www.docker.com");
		sixthResult.setSnippet("Containerized application development platform");
		sixthResult.setCategory("DevOps");
		sixthResult.setSource("Docker");
		sixthResult.setRegion("Global");
		boolean sixthAdded = bing.addSearchResult(sixthResult);
		System.out.println(sixthAdded);

		BingResult seventhResult = new BingResult();
		seventhResult.setResultId(7);
		seventhResult.setTitle("Git Version Control");
		seventhResult.setUrl("https://git-scm.com");
		seventhResult.setSnippet("Distributed version control system for code");
		seventhResult.setCategory("Development");
		seventhResult.setSource("Git");
		seventhResult.setRegion("Global");
		boolean seventhAdded = bing.addSearchResult(seventhResult);
		System.out.println(seventhAdded);

		BingResult eighthResult = new BingResult();
		eighthResult.setResultId(8);
		eighthResult.setTitle("Kubernetes Documentation");
		eighthResult.setUrl("https://kubernetes.io");
		eighthResult.setSnippet("Container orchestration platform documentation");
		eighthResult.setCategory("DevOps");
		eighthResult.setSource("Kubernetes");
		eighthResult.setRegion("Global");
		boolean eighthAdded = bing.addSearchResult(eighthResult);
		System.out.println(eighthAdded);

		BingResult ninthResult = new BingResult();
		ninthResult.setResultId(9);
		ninthResult.setTitle("Netflix Tech Blog");
		ninthResult.setUrl("https://netflixtechblog.com");
		ninthResult.setSnippet("Engineering and technology articles from Netflix");
		ninthResult.setCategory("Technology");
		ninthResult.setSource("Netflix");
		ninthResult.setRegion("Global");
		boolean ninthAdded = bing.addSearchResult(ninthResult);
		System.out.println(ninthAdded);

		BingResult tenthResult = new BingResult();
		tenthResult.setResultId(10);
		tenthResult.setTitle("Stack Overflow Questions");
		tenthResult.setUrl("https://stackoverflow.com");
		tenthResult.setSnippet("Programming questions and answers community");
		tenthResult.setCategory("Programming");
		tenthResult.setSource("Stack Overflow");
		tenthResult.setRegion("Global");
		boolean tenthAdded = bing.addSearchResult(tenthResult);
		System.out.println(tenthAdded);

		BingResult eleventhResult = new BingResult();
		eleventhResult.setResultId(11);
		eleventhResult.setTitle("GitHub Source Code Hosting");
		eleventhResult.setUrl("https://github.com");
		eleventhResult.setSnippet("Code hosting and collaboration platform");
		eleventhResult.setCategory("Development");
		eleventhResult.setSource("GitHub");
		eleventhResult.setRegion("Global");
		boolean eleventhAdded = bing.addSearchResult(eleventhResult);
		System.out.println(eleventhAdded);

		BingResult twelfthResult = new BingResult();
		twelfthResult.setResultId(12);
		twelfthResult.setTitle("freeCodeCamp Learning Platform");
		twelfthResult.setUrl("https://www.freecodecamp.org");
		twelfthResult.setSnippet("Learn coding for free with projects");
		twelfthResult.setCategory("Education");
		twelfthResult.setSource("freeCodeCamp");
		twelfthResult.setRegion("Global");
		boolean twelfthAdded = bing.addSearchResult(twelfthResult);
		System.out.println(twelfthAdded);

		BingResult thirteenthResult = new BingResult();
		thirteenthResult.setResultId(13);
		thirteenthResult.setTitle("MDN Web Docs");
		thirteenthResult.setUrl("https://developer.mozilla.org");
		thirteenthResult.setSnippet("Web technology references and tutorials");
		thirteenthResult.setCategory("Web Development");
		thirteenthResult.setSource("Mozilla");
		thirteenthResult.setRegion("Global");
		boolean thirteenthAdded = bing.addSearchResult(thirteenthResult);
		System.out.println(thirteenthAdded);

		BingResult fourteenthResult = new BingResult();
		fourteenthResult.setResultId(14);
		fourteenthResult.setTitle("Coursera Online Courses");
		fourteenthResult.setUrl("https://www.coursera.org");
		fourteenthResult.setSnippet("Online courses from universities and companies");
		fourteenthResult.setCategory("Education");
		fourteenthResult.setSource("Coursera");
		fourteenthResult.setRegion("Global");
		boolean fourteenthAdded = bing.addSearchResult(fourteenthResult);
		System.out.println(fourteenthAdded);

		BingResult fifteenthResult = new BingResult();
		fifteenthResult.setResultId(15);
		fifteenthResult.setTitle("YouTube Developer APIs");
		fifteenthResult.setUrl("https://developers.google.com/youtube");
		fifteenthResult.setSnippet("Official YouTube developer APIs and tools");
		fifteenthResult.setCategory("API");
		fifteenthResult.setSource("Google");
		fifteenthResult.setRegion("Global");
		boolean fifteenthAdded = bing.addSearchResult(fifteenthResult);
		System.out.println(fifteenthAdded);

		BingResult sixteenthResult = new BingResult();
		sixteenthResult.setResultId(16);
		sixteenthResult.setTitle("Postman API Platform");
		sixteenthResult.setUrl("https://www.postman.com");
		sixteenthResult.setSnippet("Platform for API development and testing");
		sixteenthResult.setCategory("API Testing");
		sixteenthResult.setSource("Postman");
		sixteenthResult.setRegion("Global");
		boolean sixteenthAdded = bing.addSearchResult(sixteenthResult);
		System.out.println(sixteenthAdded);

		BingResult seventeenthResult = new BingResult();
		seventeenthResult.setResultId(17);
		seventeenthResult.setTitle("Jenkins Automation Server");
		seventeenthResult.setUrl("https://www.jenkins.io");
		seventeenthResult.setSnippet("Automation server for CI and CD pipelines");
		seventeenthResult.setCategory("DevOps");
		seventeenthResult.setSource("Jenkins");
		seventeenthResult.setRegion("Global");
		boolean seventeenthAdded = bing.addSearchResult(seventeenthResult);
		System.out.println(seventeenthAdded);

		BingResult eighteenthResult = new BingResult();
		eighteenthResult.setResultId(18);
		eighteenthResult.setTitle("MongoDB Database Platform");
		eighteenthResult.setUrl("https://www.mongodb.com");
		eighteenthResult.setSnippet("NoSQL database platform for developers");
		eighteenthResult.setCategory("Database");
		eighteenthResult.setSource("MongoDB");
		eighteenthResult.setRegion("Global");
		boolean eighteenthAdded = bing.addSearchResult(eighteenthResult);
		System.out.println(eighteenthAdded);

		BingResult nineteenthResult = new BingResult();
		nineteenthResult.setResultId(19);
		nineteenthResult.setTitle("Spring Boot Framework");
		nineteenthResult.setUrl("https://spring.io/projects/spring-boot");
		nineteenthResult.setSnippet("Java framework for microservices development");
		nineteenthResult.setCategory("Java");
		nineteenthResult.setSource("Spring");
		nineteenthResult.setRegion("Global");
		boolean nineteenthAdded = bing.addSearchResult(nineteenthResult);
		System.out.println(nineteenthAdded);

		bing.getSearchResults();
	
		System.out.println("----Main Ended----");
	 }
}