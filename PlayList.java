class PlayList {
	
	private String songNames[] = new String[15];   
	int index;
	
	public boolean addSongName(String songName){
		boolean isSongAdded = false;
		
		if(songName != null && !songName.isEmpty()){
		
			songNames[index] = songName;
			index++;
			
			isSongAdded = true;
		}
		else{
			System.out.println(songName+ " Song name not found!!");
		}
		
		return isSongAdded;
	}
	
	public void getSongNames(){
		for(String songName : songNames){
			if(songName != null){
				System.out.println(songName);
			}
		}
	}
	
	public boolean createSongNames(String songNames[], int size){
		boolean isSongNamesCreated = false;
		
		if(songNames != null && size == this.songNames.length){
			this.songNames = songNames;
			isSongNamesCreated = true;
		}else{
			System.out.println("Cannot add song names.. " + songNames);
		}
		
		return isSongNamesCreated;
	}
	
	public String getSongNameByIndex(int index){
		String songName = null;
		
		if(index < songNames.length){
			songName = songNames[index];
		}
		else{
			System.out.println("Index not found: " + index);
		}
		
		return songName;
	}
	
	public int getIndexBySongName(String songName){
		
		int index = 0;
		
		for(String name : songNames){
			
			if(songName != null && !songName.isEmpty()){
				
				if(name == songName){
					break;
				}
				index++;
			}
			else{
				System.out.println("Song name not found " + songName);
			}
		}
		
		return index;
	}
	
	public boolean updateSongName(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < songNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(songNames[index] == existingName){
					songNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteSongName(String songName){
		boolean isDeleted = false;

		for(int index = 0; index < songNames.length; index++){
			
			if(songName != null && !songName.isEmpty()){
				
				if(songNames[index] != null && songNames[index] == songName){
					songNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Song name not found " + songName);
			}
		}

		if(isDeleted == false){
			System.out.println(songName + " not found");
		}

		return isDeleted;
	}
}