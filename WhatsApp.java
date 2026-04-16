class WhatsApp{
    
	Message messages[] = new Message[19];
	int index;
	
	public boolean sendMessage(Message message){
		boolean isMessageSent = false;
		
		boolean isMidValid = false;
		boolean isSenderValid = false;
		boolean isReceiverValid = false;
		boolean isContentValid = false;
		boolean isTimeValid = false;
		boolean isTypeValid = false;
		
		int mId = message.getMessageId();
		if(mId > 0){
			isMidValid = true;
		}
		
		String sender = message.getSender();
		if(sender != null && !sender.isEmpty()){
			isSenderValid = true;
		}else{
			System.out.println("Sender not valid");
		}
		
		String receiver = message.getReceiver();
		if(receiver != null && !receiver.isEmpty()){
			isReceiverValid = true;
		}else{
			System.out.println("Receiver not valid");
		}
		
		String content = message.getContent();
		if(content != null && !content.isEmpty()){
			isContentValid = true;
		}else{
			System.out.println("Content not valid");
		}
		
		String time = message.getTimestamp();
		if(time != null && !time.isEmpty()){
			isTimeValid = true;
		}else{
			System.out.println("Timestamp not valid");
		}
		
		String type = message.getMessageType();
		if(type != null && !type.isEmpty()){
			isTypeValid = true;
		}else{
			System.out.println("Message type not valid");
		}
		
		if(isMidValid == true && isSenderValid == true && isReceiverValid == true && isContentValid == true && isTimeValid == true && isTypeValid == true){
			this.messages[index++] = message;
			isMessageSent = true;
		}
		
		return isMessageSent;
	}
	
	public void getMessageDetails(){
		
		System.out.println("Fetching WhatsApp Messages...........");
		
		for(Message message : messages){
			if(message != null){
				System.out.println("------------------------------------------");
				System.out.println("Message ID is : " + message.getMessageId());
				System.out.println("From : " + message.getSender());
				System.out.println("To : " + message.getReceiver());
				System.out.println("Content : " + message.getContent());
				System.out.println("Time : " + message.getTimestamp());
				System.out.println("Type : " + message.getMessageType());
				System.out.println("Delivered : " + message.getDelivered());
				System.out.println("------------------------------------------");
			}
		}
	}
}