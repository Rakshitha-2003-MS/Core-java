class Zoom{
    
	ZoomMeeting meetings[] = new ZoomMeeting[19];
	int index;
	
	public boolean addMeeting(ZoomMeeting zoomMeeting){
		boolean isMeetingAdded = false;
		
		boolean isIdValid = false;
		boolean isTopicValid = false;
		boolean isHostValid = false;
		boolean isDurationValid = false;
		boolean isLinkValid = false;
		boolean isDateValid = false;
		boolean isStatusValid = false;
		
		int mId = zoomMeeting.getMeetingId();
		if(mId >0){
			isIdValid = true;
		}
		
		String topic = zoomMeeting.getTopic();
		if(topic != null && !topic.isEmpty() ){
			isTopicValid = true;
		}else{
			System.out.println("Topic not valid");
		}
		
		String host = zoomMeeting.getHostName();
		if(host != null && !host.isEmpty()){
			isHostValid = true;
		}else{
			System.out.println("Host name not valid");
		}
		
		String duration = zoomMeeting.getDuration();
		if(duration != null && !duration.isEmpty() ){
			isDurationValid = true;
		}else{
			System.out.println("Duration not valid");
		}
		
		String link = zoomMeeting.getMeetingLink();
		if(link != null && !link.isEmpty()){
			isLinkValid = true;
		}else{
			System.out.println("Meeting link not valid");
		}
		
		String date = zoomMeeting.getDate();
		if(date != null && !date.isEmpty() && date.length() >= 8){
			isDateValid = true;
		}else{
			System.out.println("Date not valid");
		}
		
		String status = zoomMeeting.getStatus();
		if(status != null && !status.isEmpty()){
			isStatusValid = true;
		}else{
			System.out.println("Status not valid");
		}
		
		if(isIdValid == true && isTopicValid == true && isHostValid == true && isDurationValid == true && 
		   isLinkValid == true && isDateValid == true && isStatusValid == true){
			this.meetings[index++] = zoomMeeting;
			isMeetingAdded = true;
		}
		
		return isMeetingAdded;
	}
	
	public void getMeetingDetails(){
    
		System.out.println("Fetching Zoom Meeting Details...........");
    
		for(ZoomMeeting zoomMeeting : meetings){
			if(zoomMeeting != null){
				System.out.println("------------------------------------------");
				System.out.println("Meeting id is : " + zoomMeeting.getMeetingId());
				System.out.println("Topic is : " + zoomMeeting.getTopic());
				System.out.println("Host name is : " + zoomMeeting.getHostName());
				System.out.println("Duration is : " + zoomMeeting.getDuration());
				System.out.println("Meeting link is : " + zoomMeeting.getMeetingLink());
				System.out.println("Date is : " + zoomMeeting.getDate());
				System.out.println("Status is : " + zoomMeeting.getStatus());
				System.out.println("------------------------------------------");
			}
		}
	}
}