class GovernmentExecutor {

	public static void main(String[] args) {
	
		Government gov = new Government();

		gov.addCompetitiveExam("UPSC Civil Services");
		gov.addCompetitiveExam("SSC CGL");
		gov.addCompetitiveExam("SSC CHSL");
		gov.addCompetitiveExam("IBPS PO");
		gov.addCompetitiveExam("IBPS Clerk");
		gov.addCompetitiveExam("RRB NTPC");
		gov.addCompetitiveExam("RRB Group D");
		gov.addCompetitiveExam("State PSC");
		gov.addCompetitiveExam("Railway RPF");

		gov.getCompetitiveExamNames();
		
		int examByIndex = 3;
		String exam1 = gov.getCompetitiveExamByIndex(examByIndex);
		System.out.println("\nThe exam in index " + examByIndex + " is: " + exam1);
		
		String indexByExam = "SSC CGL";
		int index = gov.getIndexByExamName(indexByExam);
		System.out.println("\nThe index of " + indexByExam + " is: " + index);
		
		boolean updatedExam = gov.updateCompetitiveExam("IBPS PO", "IBPS Probationary Officer");
		System.out.println("\nThe updated exam is: " + updatedExam);
		
		gov.getCompetitiveExamNames();
		
		boolean deletedExam = gov.deleteCompetitiveExam("RRB Group D");
		System.out.println("\nThe deleted exam is: " + deletedExam);
		
		gov.getCompetitiveExamNames();
		
		System.out.println("\nThe competitive exam names array values..");
		String competitiveExamNames[] = {
			"UPSC Civil Services", "SSC CGL", "SSC CHSL", "IBPS PO", "IBPS Clerk",
			"RRB NTPC", "RRB Group D", "State PSC", "Railway RPF"};
		gov.createCompetitiveExamNames(competitiveExamNames, 9);
		
		gov.getCompetitiveExamNames();
	}
}