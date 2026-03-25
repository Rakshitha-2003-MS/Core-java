class Television {
	
	private String channelNames[] = new String[17];   
	int index;
	
	public boolean addChannel(String channelName){
		boolean isChannelAdded = false;
		
		if(channelName != null && !channelName.isEmpty()){
		
		channelNames[index] = channelName;
		index++;
		
		isChannelAdded = true;
		
	}
	else{
		System.out.println(channelName+ "Channel name not found!!");
	}
	
	return isChannelAdded;
	}
	
	public void getChannelNames(){
		for(String channelName : channelNames){
			System.out.println(channelName);
		}
	}
}
