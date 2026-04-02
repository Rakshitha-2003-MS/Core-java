class AppManager{

	//manage appNames
	//String appNames = {null, null,....};
	
	private String appNames[] = new String[4];   //dataType arrayName[] = new dataType[size]; 
	//int index;
	
	public boolean addAppName(String appName){
		boolean isAppAdded = false;
		int index = 0;
		
		appNames[index] = appName;
		index++;
		
		isAppAdded = true;
		
	
	return isAppAdded;
	}
	
	public void getAppNames(){
		for(String appName : appNames){
			System.out.println(appName);
		}
	}
}
