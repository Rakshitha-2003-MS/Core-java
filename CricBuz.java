class CricBuz {
	
	private String teamNames[] = new String[8];   
	int index;
	
	public boolean addTeamName(String teamName){
		boolean isTeamAdded = false;
		
		if(teamName != null && !teamName.isEmpty()){
		
			teamNames[index] = teamName;
			index++;
			
			isTeamAdded = true;
		}
		else{
			System.out.println(teamName+ " Team name not found!!");
		}
		
		return isTeamAdded;
	}
	
	public void getTeamNames(){
		for(String teamName : teamNames){
			if(teamName != null){
				System.out.println(teamName);
			}
		}
	}
	
	public boolean createTeamNames(String teamNames[], int size){
		boolean isTeamNamesCreated = false;
		
		if(teamNames != null && size == this.teamNames.length){
			this.teamNames = teamNames;
			isTeamNamesCreated = true;
		}else{
			System.out.println("Cannot add team names.. " + teamNames);
		}
		
		return isTeamNamesCreated;
	}
	
	
	public String getTeamNameByIndex(int index){
		String team = null;
		
		if(index < teamNames.length){
			team = teamNames[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return team;
	}
	
	public int getIndexByTeamName(String teamName){
		
		int index = 0;
		
		for(String name : teamNames){
			if(teamName != null && !teamName.isEmpty()){
				
				if(name != teamName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Team name not found " + teamName);
			}
		}
		
		return index;
	}
	
	public boolean updateTeamName(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < teamNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(teamNames[index] == existingName){
					teamNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteTeamName(String teamName){
		boolean isDeleted = false;

		for(int index = 0; index < teamNames.length; index++){
			
			if(teamName != null && !teamName.isEmpty()){
				
				if(teamNames[index] != null && teamNames[index] == teamName){
					teamNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Team name not found " + teamName);
			}
		}

		if(isDeleted == false){
			System.out.println(teamName + " not found");
		}

		return isDeleted;
	}
}