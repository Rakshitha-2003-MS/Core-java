class NetflixExecutor {

	public static void main(String[] series){
	
		Netflix netflix = new Netflix();
		
		netflix.addWebSeries("Stranger Things");
		netflix.addWebSeries("Money Heist");
		netflix.addWebSeries("Dark");
		netflix.addWebSeries("The Witcher");
		netflix.addWebSeries("Breaking Bad");
		netflix.addWebSeries("Ozark");
		netflix.addWebSeries("Better Call Saul");
		netflix.addWebSeries("Game of Thrones");
		netflix.addWebSeries("Suits");
		netflix.addWebSeries("The Crown");
		netflix.addWebSeries("Stranger Things 2");
		netflix.addWebSeries("Money Heist 2");
		netflix.addWebSeries("Dark 2");
		netflix.addWebSeries("The Witcher 2");
		netflix.addWebSeries("Breaking Bad 2");
		netflix.addWebSeries("Ozark 2");
		netflix.addWebSeries("Better Call Saul 2");
		netflix.addWebSeries("Game of Thrones 2");
		
		netflix.getWebSeries();
		
		int seriesByIndex = 9;
		String series1 = netflix.getWebSeriesByIndex(seriesByIndex);
		System.out.println("\nThe web series in index " + seriesByIndex + " is: " + series1);
		
		String indexBySeries = "Dark";
		int index = netflix.getIndexByWebSeries(indexBySeries);
		System.out.println("\nThe index of " + indexBySeries + " is: " + index);
		
		boolean updatedSeries = netflix.updateWebSeries("Dark", "Dark Season 1");
		System.out.println("\nThe updated web series is: " + updatedSeries);
		
		netflix.getWebSeries();
		
		boolean deletedSeries = netflix.deleteWebSeries("Suits");
		System.out.println("\nThe deleted web series is: " + deletedSeries);
		
		netflix.getWebSeries();
	}
}