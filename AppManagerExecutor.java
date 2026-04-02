class AppManagerExecutor{

	public static void main(String[] apps){
	
		AppManager appManager = new AppManager();
		
		//appManager.appNames[0] = "Instagram";

		//String appNames[] = new String[4];
		//appManager.appNames = appNames;
		
		appManager.addAppName("Whatsapp");
		appManager.addAppName("LinkedIn");
		appManager.addAppName("Ajio");
		appManager.addAppName("Dhi");
		
		appManager.getAppNames();
	}
}
		