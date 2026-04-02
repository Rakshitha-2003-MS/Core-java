class Government {
	
	private String competitiveExamNames[] = new String[9];   
	int index;
	
	public boolean addCompetitiveExam(String competitiveExamName){
		boolean isExamAdded = false;
		
		if(competitiveExamName != null && !competitiveExamName.isEmpty()){
		
			competitiveExamNames[index] = competitiveExamName;
			index++;
			
			isExamAdded = true;
		}
		else{
			System.out.println(competitiveExamName+ " Competitive exam name not found!!");
		}
		
		return isExamAdded;
	}
	
	public void getCompetitiveExamNames(){
		for(String competitiveExamName : competitiveExamNames){
			if(competitiveExamName != null){
				System.out.println(competitiveExamName);
			}
		}
	}
	
	public boolean createCompetitiveExamNames(String competitiveExamNames[], int size){
		boolean isCompetitiveExamNamesCreated = false;
		
		if(competitiveExamNames != null && size == this.competitiveExamNames.length){
			this.competitiveExamNames = competitiveExamNames;
			isCompetitiveExamNamesCreated = true;
		}else{
			System.out.println("Cannot add competitive exam names.. " + competitiveExamNames);
		}
		
		return isCompetitiveExamNamesCreated;
	}
	
	public String getCompetitiveExamByIndex(int index){
		String exam = null;
		
		if(index < competitiveExamNames.length){
			exam = competitiveExamNames[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return exam;
	}
	
	public int getIndexByExamName(String examName){
		
		int index = 0;
		
		for(String name : competitiveExamNames){
			if(examName != null && !examName.isEmpty()){
				
				if(name != examName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Exam name not found " + examName);
			}
		}
		
		return index;
	}
	
	public boolean updateCompetitiveExam(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < competitiveExamNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(competitiveExamNames[index] == existingName){
					competitiveExamNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteCompetitiveExam(String examName){
		boolean isDeleted = false;

		for(int index = 0; index < competitiveExamNames.length; index++){
			
			if(examName != null && !examName.isEmpty()){
				
				if(competitiveExamNames[index] != null && competitiveExamNames[index] == examName){
					competitiveExamNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Exam name not found " + examName);
			}
		}

		if(isDeleted == false){
			System.out.println(examName + " not found");
		}

		return isDeleted;
	}
}class Government {
	
	private String competitiveExamNames[] = new String[9];   
	int index;
	
	public boolean addCompetitiveExam(String competitiveExamName){
		boolean isExamAdded = false;
		
		if(competitiveExamName != null && !competitiveExamName.isEmpty()){
		
			competitiveExamNames[index] = competitiveExamName;
			index++;
			
			isExamAdded = true;
		}
		else{
			System.out.println(competitiveExamName+ " Competitive exam name not found!!");
		}
		
		return isExamAdded;
	}
	
	public void getCompetitiveExamNames(){
		for(String competitiveExamName : competitiveExamNames){
			if(competitiveExamName != null){
				System.out.println(competitiveExamName);
			}
		}
	}
	
	public String getCompetitiveExamByIndex(int index){
		String exam = null;
		
		if(index < competitiveExamNames.length){
			exam = competitiveExamNames[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return exam;
	}
	
	public int getIndexByExamName(String examName){
		
		int index = 0;
		
		for(String name : competitiveExamNames){
			if(examName != null && !examName.isEmpty()){
				
				if(name != examName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Exam name not found " + examName);
			}
		}
		
		return index;
	}
	
	public boolean updateCompetitiveExam(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < competitiveExamNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(competitiveExamNames[index] == existingName){
					competitiveExamNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteCompetitiveExam(String examName){
		boolean isDeleted = false;

		for(int index = 0; index < competitiveExamNames.length; index++){
			
			if(examName != null && !examName.isEmpty()){
				
				if(competitiveExamNames[index] != null && competitiveExamNames[index] == examName){
					competitiveExamNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Exam name not found " + examName);
			}
		}

		if(isDeleted == false){
			System.out.println(examName + " not found");
		}

		return isDeleted;
	}
}