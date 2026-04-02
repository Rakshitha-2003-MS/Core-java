class ApplicationExecutor{

	public static void main(String[] application){
	
		ApplicationInfo appInfo = new ApplicationInfo();
		
		appInfo.setAppId(1);
		appInfo.setAppName("Ajio");
		appInfo.setAppVersion("9.31.1");
		appInfo.setAppRequiredOS("Android 10 and up");
		appInfo.setAppDownloads("10,00,00,000+downloads");
		appInfo.setAppReleaseDate("31 Aug 2016");
		appInfo.setAppUpdatedOn("15 Mar 2026");
		appInfo.setAppOfferedBy("Reliance Retail Ltd");
		
	
		int appId = appInfo.getAppId();
		System.out.println("The app id is: "+ appId);
		
		String appName = appInfo.getAppVersion();
		System.out.println("The app name is: " + appName);
		
		String requiresOS = appInfo.getAppRequiredOS();
		System.out.println("The required OS for " + appName + "is :" + requiresOS);
		
		String downloads = appInfo.getAppDownloads();
		System.out.println("The number of downloads for " + appName + "is :" + downloads);
		
		String releaseDate = appInfo.getAppReleaseDate();
		System.out.println("The release date for " + appName + "is :" + releaseDate);
		
		String updatedOn = appInfo.getAppUpdatedOn();
		System.out.println("The updated date for " + appName + "is :" + updatedOn);
		
		String offeredBy = appInfo.getAppOfferedBy();
		System.out.println("The" +appName + "is offered by :" + offeredBy);
	}
}
		