class GoogleRunner{
     
	 public static void main(String[] search){
	    System.out.println("----Main Started----");
		 
		Google google = new Google();
	
		SearchResult firstResult = new SearchResult();
		firstResult.setResultId(1);
		firstResult.setTitle("Java Programming Tutorial");
		firstResult.setUrl("https://www.geeksforgeeks.org/java");
		firstResult.setDescription("Learn Java programming from basics to advanced");
		firstResult.setCategory("Programming");
		firstResult.setSource("GeeksforGeeks");
		firstResult.setLanguage("English");
		boolean firstAdded = google.addSearchResult(firstResult);
		System.out.println(firstAdded);

		SearchResult secondResult = new SearchResult();
		secondResult.setResultId(2);
		secondResult.setTitle("Myntra Fashion Shopping");
		secondResult.setUrl("https://www.myntra.com");
		secondResult.setDescription("Online shopping for fashion and lifestyle");
		secondResult.setCategory("Shopping");
		secondResult.setSource("Myntra");
		secondResult.setLanguage("English");
		boolean secondAdded = google.addSearchResult(secondResult);
		System.out.println(secondAdded);

		SearchResult thirdResult = new SearchResult();
		thirdResult.setResultId(3);
		thirdResult.setTitle("React JS Documentation");
		thirdResult.setUrl("https://reactjs.org");
		thirdResult.setDescription("Official React documentation and guides");
		thirdResult.setCategory("Web Development");
		thirdResult.setSource("React");
		thirdResult.setLanguage("English");
		boolean thirdAdded = google.addSearchResult(thirdResult);
		System.out.println(thirdAdded);

		SearchResult fourthResult = new SearchResult();
		fourthResult.setResultId(4);
		fourthResult.setTitle("Python Data Science");
		fourthResult.setUrl("https://pandas.pydata.org");
		fourthResult.setDescription("Python data analysis library documentation");
		fourthResult.setCategory("Data Science");
		fourthResult.setSource("Pandas");
		fourthResult.setLanguage("English");
		boolean fourthAdded = google.addSearchResult(fourthResult);
		System.out.println(fourthAdded);

		SearchResult fifthResult = new SearchResult();
		fifthResult.setResultId(5);
		fifthResult.setTitle("AWS Cloud Services");
		fifthResult.setUrl("https://aws.amazon.com");
		fifthResult.setDescription("Amazon Web Services cloud platform");
		fifthResult.setCategory("Cloud Computing");
		fifthResult.setSource("AWS");
		fifthResult.setLanguage("English");
		boolean fifthAdded = google.addSearchResult(fifthResult);
		System.out.println(fifthAdded);

		SearchResult sixthResult = new SearchResult();
		sixthResult.setResultId(6);
		sixthResult.setTitle("Docker Container Guide");
		sixthResult.setUrl("https://docs.docker.com");
		sixthResult.setDescription("Docker containerization platform docs");
		sixthResult.setCategory("DevOps");
		sixthResult.setSource("Docker");
		sixthResult.setLanguage("English");
		boolean sixthAdded = google.addSearchResult(sixthResult);
		System.out.println(sixthAdded);

		SearchResult seventhResult = new SearchResult();
		seventhResult.setResultId(7);
		seventhResult.setTitle("Git Version Control");
		seventhResult.setUrl("https://git-scm.com");
		seventhResult.setDescription("Distributed version control system");
		seventhResult.setCategory("Version Control");
		seventhResult.setSource("Git");
		seventhResult.setLanguage("English");
		boolean seventhAdded = google.addSearchResult(seventhResult);
		System.out.println(seventhAdded);

		SearchResult eighthResult = new SearchResult();
		eighthResult.setResultId(8);
		eighthResult.setTitle("Kubernetes Orchestration");
		eighthResult.setUrl("https://kubernetes.io");
		eighthResult.setDescription("Container orchestration platform");
		eighthResult.setCategory("DevOps");
		eighthResult.setSource("Kubernetes");
		eighthResult.setLanguage("English");
		boolean eighthAdded = google.addSearchResult(eighthResult);
		System.out.println(eighthAdded);

		SearchResult ninthResult = new SearchResult();
		ninthResult.setResultId(9);
		ninthResult.setTitle("Netflix Engineering Blog");
		ninthResult.setUrl("https://netflixtechblog.com");
		ninthResult.setDescription("Netflix technology and engineering insights");
		ninthResult.setCategory("Technology");
		ninthResult.setSource("Netflix");
		ninthResult.setLanguage("English");
		boolean ninthAdded = google.addSearchResult(ninthResult);
		System.out.println(ninthAdded);

		SearchResult tenthResult = new SearchResult();
		tenthResult.setResultId(10);
		tenthResult.setTitle("Stack Overflow Q&A");
		tenthResult.setUrl("https://stackoverflow.com");
		tenthResult.setDescription("Programming Q&A community platform");
		tenthResult.setCategory("Programming");
		tenthResult.setSource("Stack Overflow");
		tenthResult.setLanguage("English");
		boolean tenthAdded = google.addSearchResult(tenthResult);
		System.out.println(tenthAdded);

		SearchResult eleventhResult = new SearchResult();
		eleventhResult.setResultId(11);
		eleventhResult.setTitle("GitHub Source Code");
		eleventhResult.setUrl("https://github.com");
		eleventhResult.setDescription("Code collaboration and version control");
		eleventhResult.setCategory("Development");
		eleventhResult.setSource("GitHub");
		eleventhResult.setLanguage("English");
		boolean eleventhAdded = google.addSearchResult(eleventhResult);
		System.out.println(eleventhAdded);

		SearchResult twelfthResult = new SearchResult();
		twelfthResult.setResultId(12);
		twelfthResult.setTitle("FreeCodeCamp Learn");
		twelfthResult.setUrl("https://freecodecamp.org");
		twelfthResult.setDescription("Free coding tutorials and projects");
		twelfthResult.setCategory("Education");
		twelfthResult.setSource("freeCodeCamp");
		twelfthResult.setLanguage("English");
		boolean twelfthAdded = google.addSearchResult(twelfthResult);
		System.out.println(twelfthAdded);

		SearchResult thirteenthResult = new SearchResult();
		thirteenthResult.setResultId(13);
		thirteenthResult.setTitle("MDN Web Docs");
		thirteenthResult.setUrl("https://developer.mozilla.org");
		thirteenthResult.setDescription("Web technologies reference documentation");
		thirteenthResult.setCategory("Web Development");
		thirteenthResult.setSource("Mozilla");
		thirteenthResult.setLanguage("English");
		boolean thirteenthAdded = google.addSearchResult(thirteenthResult);
		System.out.println(thirteenthAdded);

		SearchResult fourteenthResult = new SearchResult();
		fourteenthResult.setResultId(14);
		fourteenthResult.setTitle("Coursera Online Courses");
		fourteenthResult.setUrl("https://coursera.org");
		fourteenthResult.setDescription("Online learning platform with courses");
		fourteenthResult.setCategory("Education");
		fourteenthResult.setSource("Coursera");
		fourteenthResult.setLanguage("English");
		boolean fourteenthAdded = google.addSearchResult(fourteenthResult);
		System.out.println(fourteenthAdded);

		SearchResult fifteenthResult = new SearchResult();
		fifteenthResult.setResultId(15);
		fifteenthResult.setTitle("YouTube Developer");
		fifteenthResult.setUrl("https://developers.google.com/youtube");
		fifteenthResult.setDescription("YouTube Data API documentation");
		fifteenthResult.setCategory("API");
		fifteenthResult.setSource("Google");
		fifteenthResult.setLanguage("English");
		boolean fifteenthAdded = google.addSearchResult(fifteenthResult);
		System.out.println(fifteenthAdded);

		SearchResult sixteenthResult = new SearchResult();
		sixteenthResult.setResultId(16);
		sixteenthResult.setTitle("Postman API Testing");
		sixteenthResult.setUrl("https://postman.com");
		sixteenthResult.setDescription("API development environment platform");
		sixteenthResult.setCategory("API Testing");
		sixteenthResult.setSource("Postman");
		sixteenthResult.setLanguage("English");
		boolean sixteenthAdded = google.addSearchResult(sixteenthResult);
		System.out.println(sixteenthAdded);

		SearchResult seventeenthResult = new SearchResult();
		seventeenthResult.setResultId(17);
		seventeenthResult.setTitle("Jenkins CI/CD");
		seventeenthResult.setUrl("https://jenkins.io");
		seventeenthResult.setDescription("Automation server for CI/CD pipelines");
		seventeenthResult.setCategory("DevOps");
		seventeenthResult.setSource("Jenkins");
		seventeenthResult.setLanguage("English");
		boolean seventeenthAdded = google.addSearchResult(seventeenthResult);
		System.out.println(seventeenthAdded);

		SearchResult eighteenthResult = new SearchResult();
		eighteenthResult.setResultId(18);
		eighteenthResult.setTitle("MongoDB Database");
		eighteenthResult.setUrl("https://mongodb.com");
		eighteenthResult.setDescription("NoSQL document database platform");
		eighteenthResult.setCategory("Database");
		eighteenthResult.setSource("MongoDB");
		eighteenthResult.setLanguage("English");
		boolean eighteenthAdded = google.addSearchResult(eighteenthResult);
		System.out.println(eighteenthAdded);

		SearchResult nineteenthResult = new SearchResult();
		nineteenthResult.setResultId(19);
		nineteenthResult.setTitle("Spring Boot Framework");
		nineteenthResult.setUrl("https://spring.io/projects/spring-boot");
		nineteenthResult.setDescription("Java framework for microservices");
		nineteenthResult.setCategory("Java");
		nineteenthResult.setSource("Spring");
		nineteenthResult.setLanguage("English");
		boolean nineteenthAdded = google.addSearchResult(nineteenthResult);
		System.out.println(nineteenthAdded);

		google.getSearchResults();
	
		System.out.println("----Main Ended----");
	 }
}