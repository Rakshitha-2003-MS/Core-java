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
		System.out.println(competitiveExamName+ "Competitive exam name not found!!");
	}
	
	return isExamAdded;
	}
	
	public void getCompetitiveExamNames(){
		for(String competitiveExamName : competitiveExamNames){
			System.out.println(competitiveExamName);
		}
	}
}
