class ShoppingAppExecutor{

	public static void main(String[] shop){
	
		ShoppingApps shoppingApps = new ShoppingApps();
		
		//String appName = "Ajio";
		//boolean isAppAdded = shoppingApps.addAppName(appName);
		//System.out.println(appName + " is added " + isAppAdded);
		shoppingApps.addAppName("Ajiogram");
		shoppingApps.addAppName("Mnntra");
		shoppingApps.addAppName("New me");
		shoppingApps.addAppName("H&M");
		shoppingApps.addAppName("Savana");
		shoppingApps.addAppName("Zara");
		shoppingApps.addAppName("Urbanic");
		shoppingApps.addAppName("SSS");
		
		shoppingApps.getAppNames();
		
		int appNameByIndex = 3;
		String appName1 = shoppingApps.getAppNameByIndex(appNameByIndex);
		System.out.println("\nThe app name in index " + appNameByIndex + " is: " + appName1 );
		
		String indexByAppName = "Zara";
		int index = shoppingApps.getIndexByAppName(indexByAppName);
		System.out.println("\nThe index of " + indexByAppName + " is: " + index);
		
		boolean updatedApp = shoppingApps.updateAppName("Ajiogram", "Ajioluxe");
		System.out.println("\nThe updated app name is: " + updatedApp);
		
		//updatedApp = shoppingApps.updateAppName("SSS", "Street Style Store");
		//System.out.println("\nThe updated app name is: " + updatedApp);
		
		shoppingApps.getAppNames();
		
		boolean deletedApp = shoppingApps.deleteAppName("Urbanic");
		System.out.println("\nThe deleted app name is: " + deletedApp);
		
		shoppingApps.getAppNames();
	}
}