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
    }
}
