class Message{

	private int messageId;
	private String sender;
	private String receiver;
	private String content;
	private String timestamp;
	private String messageType;
	private boolean isDelivered;
	
	public Message(){
		
	}
	
	public void setMessageId(int messageId){
		this.messageId = messageId;
	}
	public int getMessageId(){
		return this.messageId;
	}
	
	public void setSender(String sender){
		this.sender = sender;
	}
	public String getSender(){
		return this.sender;
	}
	
	public void setReceiver(String receiver){
		this.receiver = receiver;
	}
	public String getReceiver(){
		return this.receiver;
	}
	
	public void setContent(String content){
		this.content = content;
	}
	public String getContent(){
		return this.content;
	}
	
	public void setTimestamp(String timestamp){
		this.timestamp = timestamp;
	}
	public String getTimestamp(){
		return this.timestamp;
	}
	
	public void setMessageType(String messageType){
		this.messageType = messageType;
	}
	public String getMessageType(){
		return this.messageType;
	}
	
	public void setDelivered(boolean isDelivered){
		this.isDelivered = isDelivered;
	}
	public boolean getDelivered(){
		return this.isDelivered;
	}
}