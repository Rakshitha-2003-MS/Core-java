class ZoomRunner{
     
	public static void main(String[] args){
	    System.out.println("----Main Started----");
		 
		Zoom zoom = new Zoom();
		 
		ZoomMeeting firstMeeting = new ZoomMeeting();
		firstMeeting.setMeetingId(1001);
		firstMeeting.setTopic("Java Training");
		firstMeeting.setHostName("Rakshitha");
		firstMeeting.setDuration("2 Hours");
		firstMeeting.setMeetingLink("zoom.us/j/123456789");
		firstMeeting.setDate("07-04-2026");
		firstMeeting.setStatus("Active");
		boolean firstAdded = zoom.addMeeting(firstMeeting);
		System.out.println(firstAdded);

		ZoomMeeting secondMeeting = new ZoomMeeting();
		secondMeeting.setMeetingId(1002);
		secondMeeting.setTopic("Project Review");
		secondMeeting.setHostName("Manager");
		secondMeeting.setDuration("1 Hour");
		secondMeeting.setMeetingLink("zoom.us/j/987654321");
		secondMeeting.setDate("08-04-2026");
		secondMeeting.setStatus("Scheduled");
		boolean secondAdded = zoom.addMeeting(secondMeeting);
		System.out.println(secondAdded);

		ZoomMeeting thirdMeeting = new ZoomMeeting();
		thirdMeeting.setMeetingId(1003);
		thirdMeeting.setTopic("Team Standup");
		thirdMeeting.setHostName("Lead");
		thirdMeeting.setDuration("30 Mins");
		thirdMeeting.setMeetingLink("zoom.us/j/456789123");
		thirdMeeting.setDate("09-04-2026");
		thirdMeeting.setStatus("Planned");
		boolean thirdAdded = zoom.addMeeting(thirdMeeting);
		System.out.println(thirdAdded);

		ZoomMeeting fourthMeeting = new ZoomMeeting();
		fourthMeeting.setMeetingId(1004);
		fourthMeeting.setTopic("Client Call");
		fourthMeeting.setHostName("Anil");
		fourthMeeting.setDuration("45 Mins");
		fourthMeeting.setMeetingLink("zoom.us/j/741852963");
		fourthMeeting.setDate("10-04-2026");
		fourthMeeting.setStatus("Active");
		boolean fourthAdded = zoom.addMeeting(fourthMeeting);
		System.out.println(fourthAdded);

		ZoomMeeting fifthMeeting = new ZoomMeeting();
		fifthMeeting.setMeetingId(1005);
		fifthMeeting.setTopic("Mock Interview");
		fifthMeeting.setHostName("Priya");
		fifthMeeting.setDuration("1 Hour");
		fifthMeeting.setMeetingLink("zoom.us/j/159753486");
		fifthMeeting.setDate("11-04-2026");
		fifthMeeting.setStatus("Planned");
		boolean fifthAdded = zoom.addMeeting(fifthMeeting);
		System.out.println(fifthAdded);

		ZoomMeeting sixthMeeting = new ZoomMeeting();
		sixthMeeting.setMeetingId(1006);
		sixthMeeting.setTopic("HR Meeting");
		sixthMeeting.setHostName("Megha");
		sixthMeeting.setDuration("40 Mins");
		sixthMeeting.setMeetingLink("zoom.us/j/753159852");
		sixthMeeting.setDate("12-04-2026");
		sixthMeeting.setStatus("Active");
		boolean sixthAdded = zoom.addMeeting(sixthMeeting);
		System.out.println(sixthAdded);

		ZoomMeeting seventhMeeting = new ZoomMeeting();
		seventhMeeting.setMeetingId(1007);
		seventhMeeting.setTopic("Sprint Planning");
		seventhMeeting.setHostName("Kiran");
		seventhMeeting.setDuration("90 Mins");
		seventhMeeting.setMeetingLink("zoom.us/j/369258147");
		seventhMeeting.setDate("13-04-2026");
		seventhMeeting.setStatus("Planned");
		boolean seventhAdded = zoom.addMeeting(seventhMeeting);
		System.out.println(seventhAdded);

		ZoomMeeting eighthMeeting = new ZoomMeeting();
		eighthMeeting.setMeetingId(1008);
		eighthMeeting.setTopic("Code Review");
		eighthMeeting.setHostName("Ravi");
		eighthMeeting.setDuration("50 Mins");
		eighthMeeting.setMeetingLink("zoom.us/j/258147369");
		eighthMeeting.setDate("14-04-2026");
		eighthMeeting.setStatus("Active");
		boolean eighthAdded = zoom.addMeeting(eighthMeeting);
		System.out.println(eighthAdded);

		ZoomMeeting ninthMeeting = new ZoomMeeting();
		ninthMeeting.setMeetingId(1009);
		ninthMeeting.setTopic("Testing Session");
		ninthMeeting.setHostName("Divya");
		ninthMeeting.setDuration("75 Mins");
		ninthMeeting.setMeetingLink("zoom.us/j/951357852");
		ninthMeeting.setDate("15-04-2026");
		ninthMeeting.setStatus("Scheduled");
		boolean ninthAdded = zoom.addMeeting(ninthMeeting);
		System.out.println(ninthAdded);

		ZoomMeeting tenthMeeting = new ZoomMeeting();
		tenthMeeting.setMeetingId(1010);
		tenthMeeting.setTopic("Backend Discussion");
		tenthMeeting.setHostName("Suresh");
		tenthMeeting.setDuration("60 Mins");
		tenthMeeting.setMeetingLink("zoom.us/j/456123789");
		tenthMeeting.setDate("16-04-2026");
		tenthMeeting.setStatus("Active");
		boolean tenthAdded = zoom.addMeeting(tenthMeeting);
		System.out.println(tenthAdded);

		ZoomMeeting eleventhMeeting = new ZoomMeeting();
		eleventhMeeting.setMeetingId(1011);
		eleventhMeeting.setTopic("Frontend Meeting");
		eleventhMeeting.setHostName("Nisha");
		eleventhMeeting.setDuration("55 Mins");
		eleventhMeeting.setMeetingLink("zoom.us/j/654987321");
		eleventhMeeting.setDate("17-04-2026");
		eleventhMeeting.setStatus("Planned");
		boolean eleventhAdded = zoom.addMeeting(eleventhMeeting);
		System.out.println(eleventhAdded);

		ZoomMeeting twelfthMeeting = new ZoomMeeting();
		twelfthMeeting.setMeetingId(1012);
		twelfthMeeting.setTopic("Deployment Call");
		twelfthMeeting.setHostName("Arun");
		twelfthMeeting.setDuration("35 Mins");
		twelfthMeeting.setMeetingLink("zoom.us/j/852456123");
		twelfthMeeting.setDate("18-04-2026");
		twelfthMeeting.setStatus("Scheduled");
		boolean twelfthAdded = zoom.addMeeting(twelfthMeeting);
		System.out.println(twelfthAdded);

		ZoomMeeting thirteenthMeeting = new ZoomMeeting();
		thirteenthMeeting.setMeetingId(1013);
		thirteenthMeeting.setTopic("Design Meeting");
		thirteenthMeeting.setHostName("Pooja");
		thirteenthMeeting.setDuration("70 Mins");
		thirteenthMeeting.setMeetingLink("zoom.us/j/321789654");
		thirteenthMeeting.setDate("19-04-2026");
		thirteenthMeeting.setStatus("Active");
		boolean thirteenthAdded = zoom.addMeeting(thirteenthMeeting);
		System.out.println(thirteenthAdded);

		ZoomMeeting fourteenthMeeting = new ZoomMeeting();
		fourteenthMeeting.setMeetingId(1014);
		fourteenthMeeting.setTopic("Database Review");
		fourteenthMeeting.setHostName("Vikram");
		fourteenthMeeting.setDuration("65 Mins");
		fourteenthMeeting.setMeetingLink("zoom.us/j/147258369");
		fourteenthMeeting.setDate("20-04-2026");
		fourteenthMeeting.setStatus("Planned");
		boolean fourteenthAdded = zoom.addMeeting(fourteenthMeeting);
		System.out.println(fourteenthAdded);

		ZoomMeeting fifteenthMeeting = new ZoomMeeting();
		fifteenthMeeting.setMeetingId(1015);
		fifteenthMeeting.setTopic("App Demo");
		fifteenthMeeting.setHostName("Sneha");
		fifteenthMeeting.setDuration("30 Mins");
		fifteenthMeeting.setMeetingLink("zoom.us/j/789321456");
		fifteenthMeeting.setDate("21-04-2026");
		fifteenthMeeting.setStatus("Scheduled");
		boolean fifteenthAdded = zoom.addMeeting(fifteenthMeeting);
		System.out.println(fifteenthAdded);

		ZoomMeeting sixteenthMeeting = new ZoomMeeting();
		sixteenthMeeting.setMeetingId(1016);
		sixteenthMeeting.setTopic("Requirements Call");
		sixteenthMeeting.setHostName("Ajay");
		sixteenthMeeting.setDuration("80 Mins");
		sixteenthMeeting.setMeetingLink("zoom.us/j/159258357");
		sixteenthMeeting.setDate("22-04-2026");
		sixteenthMeeting.setStatus("Active");
		boolean sixteenthAdded = zoom.addMeeting(sixteenthMeeting);
		System.out.println(sixteenthAdded);

		ZoomMeeting seventeenthMeeting = new ZoomMeeting();
		seventeenthMeeting.setMeetingId(1017);
		seventeenthMeeting.setTopic("Training Session");
		seventeenthMeeting.setHostName("Neha");
		seventeenthMeeting.setDuration("2 Hours");
		seventeenthMeeting.setMeetingLink("zoom.us/j/753852951");
		seventeenthMeeting.setDate("23-04-2026");
		seventeenthMeeting.setStatus("Planned");
		boolean seventeenthAdded = zoom.addMeeting(seventeenthMeeting);
		System.out.println(seventeenthAdded);

		ZoomMeeting eighteenthMeeting = new ZoomMeeting();
		eighteenthMeeting.setMeetingId(1018);
		eighteenthMeeting.setTopic("Performance Review");
		eighteenthMeeting.setHostName("Ramesh");
		eighteenthMeeting.setDuration("1 Hour");
		eighteenthMeeting.setMeetingLink("zoom.us/j/951456753");
		eighteenthMeeting.setDate("24-04-2026");
		eighteenthMeeting.setStatus("Scheduled");
		boolean eighteenthAdded = zoom.addMeeting(eighteenthMeeting);
		System.out.println(eighteenthAdded);

		ZoomMeeting nineteenthMeeting = new ZoomMeeting();
		nineteenthMeeting.setMeetingId(1019);
		nineteenthMeeting.setTopic("Final Discussion");
		nineteenthMeeting.setHostName("Deepa");
		nineteenthMeeting.setDuration("45 Mins");
		nineteenthMeeting.setMeetingLink("zoom.us/j/852741963");
		nineteenthMeeting.setDate("25-04-2026");
		nineteenthMeeting.setStatus("Active");
		boolean nineteenthAdded = zoom.addMeeting(nineteenthMeeting);
		System.out.println(nineteenthAdded);

		zoom.getMeetingDetails();
	
		System.out.println("----Main Ended----");
	}
}