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
			System.out.println(webSerie + " Web series not found!!");
		}
		
		return isWebSeriesAdded;
	}
	
	public void getWebSeries(){
		for(String series : webSeries){
			if(series != null){
				System.out.println(series);
			}
		}
	}
	
	public boolean createWebSeries(String webSeries[], int size){
		boolean isWebSeriesCreated = false;
		
		if(webSeries != null && size == this.webSeries.length){
			this.webSeries = webSeries;
			isWebSeriesCreated = true;
		}else{
			System.out.println("Cannot add web series.. " + webSeries);
		}
		
		return isWebSeriesCreated;
	}
	
	public String getWebSeriesByIndex(int index){
		String series = null;
		
		if(index < webSeries.length){
			series = webSeries[index];
		}
		else{
			System.out.println("Index not found: " + index);
		}
		
		return series;
	}
	
	public int getIndexByWebSeries(String webSerie){
		
		int index = 0;
		
		for(String name : webSeries){
			
			if(webSerie != null && !webSerie.isEmpty()){
				
				if(name == webSerie){
					break;
				}
				index++;
			}
			else{
				System.out.println("Web series not found " + webSerie);
			}
		}
		
		return index;
	}
	
	public boolean updateWebSeries(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < webSeries.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(webSeries[index] == existingName){
					webSeries[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteWebSeries(String webSerie){
		boolean isDeleted = false;

		for(int index = 0; index < webSeries.length; index++){
			
			if(webSerie != null && !webSerie.isEmpty()){
				
				if(webSeries[index] != null && webSeries[index] == webSerie){
					webSeries[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Web series not found " + webSerie);
			}
		}

		if(isDeleted == false){
			System.out.println(webSerie + " not found");
		}

		return isDeleted;
	}
}