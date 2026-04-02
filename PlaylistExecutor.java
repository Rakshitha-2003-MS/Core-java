class PlaylistExecutor {

	public static void main(String[] args) {
	
		PlayList playList = new PlayList();

		playList.addSongName("Shape of You");
		playList.addSongName("Blinding Lights");
		playList.addSongName("Levitating");
		playList.addSongName("Watermelon Sugar");
		playList.addSongName("Heat Waves");
		playList.addSongName("As It Was");
		playList.addSongName("Stay");
		playList.addSongName("Bad Guy");
		playList.addSongName("Thank U, Next");
		playList.addSongName("Sunflower");
		playList.addSongName("Senorita");
		playList.addSongName("Dance Monkey");
		playList.addSongName("Someone You Loved");
		playList.addSongName("Memories");
		playList.addSongName("High Hopes");

		playList.getSongNames();
		
		int songByIndex = 10;
		String song1 = playList.getSongNameByIndex(songByIndex);
		System.out.println("\nThe song in index " + songByIndex + " is: " + song1);
		
		String indexBySong = "Levitating";
		int index = playList.getIndexBySongName(indexBySong);
		System.out.println("\nThe index of " + indexBySong + " is: " + index);
		
		boolean updatedSong = playList.updateSongName("Shape of You", "Shape of You - Remix");
		System.out.println("\nThe updated song is: " + updatedSong);
		
		playList.getSongNames();
		
		boolean deletedSong = playList.deleteSongName("Bad Guy");
		System.out.println("\nThe deleted song is: " + deletedSong);
		
		playList.getSongNames();
		
		System.out.println("\nThe song names array values..");
		String songNames[] = {
			"Blinding Lights", "Shape of You", "Levitating", "Watermelon Sugar", "Heat Waves",
			"As It Was", "Stay", "Bad Guy", "Thank U, Next", "Sunflower",
			"Senorita", "Dance Monkey", "Someone You Loved", "Memories", "High Hopes"
		};
		playList.createSongNames(songNames, 15);
		
		playList.getSongNames();
	}
}