class ShoppingApps {

	private String appNames[] = new String[8];
	int index;
	
	public boolean addAppName(String appName){
		boolean isAppAdded = false;
		if(index < appNames.length){
		
			if(appName!=null && !appName.isEmpty()){
			
				appNames[index] = appName;
				index++;
				
				isAppAdded = true;
			}
			else{
				System.out.println(appName + "App name not found...");
			}
		}else{
			System.out.println("Invalid app name!..");
		}
			
			return isAppAdded;
	}
	
	public void getAppNames(){
		for(String appName : appNames){
			
			if(appName!=null){	
				System.out.println(appName);
			}
		}
	}
	
	public String getAppNameByIndex(int index){
		String appName = null;
		if(index < appNames.length){
			appName = appNames[index];
		}
		else{
			System.out.println("Index value not found" + index);
		}
		return appName;
	}	
	
	public int getIndexByAppName(String appName){
		
		int index = 0;
		
		for(String shopName : appNames){
			if (appName != null && !appName.isEmpty()){
				if(shopName != appName){
					index++;
				}else{
					break;
				}
			}else{
			System.out.println("App name not found"+ appName);
		}
	}
	return index;
}

		public boolean updateAppName(String existingName, String updatedName){
			boolean isAppnameUpdated = false;
			//for(String name : appNames)
				
			for(int index = 0; index<appNames.length; index++){
				if(updatedName!=null && !updatedName.isEmpty()){
					if(appNames[index] == existingName){
						appNames[index] = updatedName;
						 isAppnameUpdated = true;
					}
				}
			}
			if(isAppnameUpdated == false){
				System.out.println(existingName + "not found");
			}
			return isAppnameUpdated;
		}

	public boolean deleteAppName(String appName){
    boolean isDeleted = false;

    for(int index = 0; index < appNames.length; index++){
        if(appName != null && !appName.isEmpty()){
            
            if(appNames[index] == appName){
                appNames[index] = null; 
                isDeleted = true;
                break;
            }

        }else{
            System.out.println("App name not found " + appName);
        }
    }

    if(isDeleted == false){
        System.out.println(appName + " not found");
    }

    return isDeleted;
	}
}
