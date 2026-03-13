class Cricket {

    String team1;
    String team2;
    String venue;
    int overs;
    int players;
    String captain1;
    String captain2;
    int score1;
    int score2;
    int wickets1;
    int wickets2;
    String umpire1;
    String umpire2;
    String format;
    boolean dayMatch;
    int audience;
    int boundaries;
    int sixes;
    String manOfMatch;
    boolean finished;

    Cricket() {
		System.out.println("Default constructor invoked");
	}

    Cricket(String team1,String team2,String venue,int overs,int players,String captain1,
    String captain2,int score1,int score2,int wickets1,int wickets2,String umpire1,
    String umpire2,String format,boolean dayMatch,int audience,int boundaries,
    int sixes,String manOfMatch,boolean finished){

        this.team1 = team1;
        this.team2 = team2;
        this.venue = venue;
        this.overs = overs;
        this.players = players;
        this.captain1 = captain1;
        this.captain2 = captain2;
        this.score1 = score1;
        this.score2 = score2;
        this.wickets1 = wickets1;
        this.wickets2 = wickets2;
        this.umpire1 = umpire1;
        this.umpire2 = umpire2;
        this.format = format;
        this.dayMatch = dayMatch;
        this.audience = audience;
        this.boundaries = boundaries;
        this.sixes = sixes;
        this.manOfMatch = manOfMatch;
        this.finished = finished;
    }
}