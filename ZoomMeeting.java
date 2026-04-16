class ZoomMeeting{
    
	private int meetingId;
	private String topic;
	private String hostName;
	private String duration;
	private String meetingLink;
	private String date;
	private String status;
	
	public ZoomMeeting(){
		
	}
	
	public void setMeetingId(int meetingId){
		this.meetingId = meetingId;
	}
	public int getMeetingId(){
		return this.meetingId;
	}
	
	public void setTopic(String topic){
		this.topic = topic;
	}
	public String getTopic(){
		return this.topic;
	}
	
	public void setHostName(String hostName){
		this.hostName = hostName;
	}
	public String getHostName(){
		return this.hostName;
	}
	
	public void setDuration(String duration){
		this.duration = duration;
	}
	public String getDuration(){
		return this.duration;
	}
	
	public void setMeetingLink(String meetingLink){
		this.meetingLink = meetingLink;
	}
	public String getMeetingLink(){
		return this.meetingLink;
	}
	
	public void setDate(String date){
		this.date = date;
	}
	public String getDate(){
		return this.date;
	}
	
	public void setStatus(String status){
		this.status = status;
	}
	public String getStatus(){
		return this.status;
	}
}