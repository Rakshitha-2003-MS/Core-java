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
	
	public boolean createChannelNames(String channelNames[], int size){
		boolean isChannelNamesCreated = false;
		
		if(channelNames != null && size == this.channelNames.length){
			this.channelNames = channelNames;
			isChannelNamesCreated = true;
		}else{
			System.out.println("Cannot add channel names.. " + channelNames);
		}
		
		return isChannelNamesCreated;
	}	
	
	public String getChannelByIndex(int index){
		String channelName = null;
		
		if(index < channelNames.length){
			channelName = channelNames[index];
		}
		else{
			System.out.println("Index not found: " + index);
		}
		
		return channelName;
	}
	
		public int getIndexByTeamName(String teamName){
			
		int index = 0;
			
		for(String name : teamNames){
			if(teamName != null && !teamName.isEmpty()){
				
				if(name == teamName){
					break;
				}
				index++;
			}
			else{
				System.out.println("Team name not found " + teamName);
			}
		}
			
		return index;
	}
	
	public boolean updateChannel(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < channelNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(channelNames[index] == existingName){
					channelNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteChannel(String channelName){
		boolean isDeleted = false;

		for(int index = 0; index < channelNames.length; index++){
			
			if(channelName != null && !channelName.isEmpty()){
				
				if(channelNames[index] != null && channelNames[index] == channelName){
					channelNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Channel name not found " + channelName);
			}
		}

		if(isDeleted == false){
			System.out.println(channelName + " not found");
		}

		return isDeleted;
	}		
}
