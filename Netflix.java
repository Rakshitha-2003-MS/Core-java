class Netflix {
	
	private String webSeries[] = new String[18];   
	int index;
	
	public boolean addWebSeries(String webSerie){
		boolean isWebSeriesAdded = false;
		
		if(webSerie != null && !webSerie.isEmpty()){
		
		webSeries[index] = webSerie;
		index++;
		
		isWebSeriesAdded = true;
		
	}
	else{
		System.out.println(webSeries+ "Web series not found!!");
	}
	
	return isWebSeriesAdded;
	}
	
	public void getWebSeries(){
		for(String series : webSeries){
			System.out.println(series);
		}
	}
}
