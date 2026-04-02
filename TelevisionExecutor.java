class TelevisionExecutor {

	public static void main(String[] args) {
	
		Television tv = new Television();

		tv.addChannel("Star Sports");
		tv.addChannel("Sony Sports");
		tv.addChannel("Star Plus");
		tv.addChannel("Sony TV");
		tv.addChannel("Colors");
		tv.addChannel("Zee TV");
		tv.addChannel("ETV");
		tv.addChannel("TV9");
		tv.addChannel("News18");
		tv.addChannel("Republic TV");
		tv.addChannel("Aaj Tak");
		tv.addChannel("NDTV");
		tv.addChannel("Discovery");
		tv.addChannel("National Geographic");
		tv.addChannel("Cartoon Network");
		tv.addChannel("Nickelodeon");
		tv.addChannel("Colors Cinema");

		tv.getChannelNames();
		
		int channelByIndex = 4;
		String channel1 = tv.getChannelByIndex(channelByIndex);
		System.out.println("\nThe channel in index " + channelByIndex + " is: " + channel1);
		
		String indexByChannel = "Zee TV";
		int index = tv.getIndexByChannel(indexByChannel);
		System.out.println("\nThe index of " + indexByChannel + " is: " + index);
		
		boolean updatedChannel = tv.updateChannel("Star Sports", "Star Sports HD");
		System.out.println("\nThe updated channel is: " + updatedChannel);
		
		tv.getChannelNames();
		
		boolean deletedChannel = tv.deleteChannel("ETV");
		System.out.println("\nThe deleted channel is: " + deletedChannel);
		
		tv.getChannelNames();
	}
}