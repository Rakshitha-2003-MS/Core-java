class WhatsAppRunner{
     
	 public static void main(String[] chat){
	    System.out.println("----Main Started----");
		 
		WhatsApp whatsapp = new WhatsApp();
		 
		Message firstMessage = new Message();
		firstMessage.setMessageId(1);
		firstMessage.setSender("Rakshitha");
		firstMessage.setReceiver("Prasad");
		firstMessage.setContent("Hey, how are you?");
		firstMessage.setTimestamp("10:15 PM");
		firstMessage.setMessageType("Text");
		firstMessage.setDelivered(true);
		boolean firstSent = whatsapp.sendMessage(firstMessage);
		System.out.println(firstSent);

		Message secondMessage = new Message();
		secondMessage.setMessageId(2);
		secondMessage.setSender("Prasad");
		secondMessage.setReceiver("Rakshitha");
		secondMessage.setContent("I'm good! Working on Java project");
		secondMessage.setTimestamp("10:16 PM");
		secondMessage.setMessageType("Text");
		secondMessage.setDelivered(true);
		boolean secondSent = whatsapp.sendMessage(secondMessage);
		System.out.println(secondSent);

		Message thirdMessage = new Message();
		thirdMessage.setMessageId(3);
		thirdMessage.setSender("Rakshitha");
		thirdMessage.setReceiver("Prasad");
		thirdMessage.setContent("Nice! Myntra project done?");
		thirdMessage.setTimestamp("10:17 PM");
		thirdMessage.setMessageType("Text");
		thirdMessage.setDelivered(true);
		boolean thirdSent = whatsapp.sendMessage(thirdMessage);
		System.out.println(thirdSent);

		Message fourthMessage = new Message();
		fourthMessage.setMessageId(4);
		fourthMessage.setSender("Prasad");
		fourthMessage.setReceiver("Rakshitha");
		fourthMessage.setContent("Yes, completed 19 products executor");
		fourthMessage.setTimestamp("10:18 PM");
		fourthMessage.setMessageType("Text");
		fourthMessage.setDelivered(true);
		boolean fourthSent = whatsapp.sendMessage(fourthMessage);
		System.out.println(fourthSent);

		Message fifthMessage = new Message();
		fifthMessage.setMessageId(5);
		fifthMessage.setSender("Rakshitha");
		fifthMessage.setReceiver("Group Chat");
		fifthMessage.setContent("Team meeting at 11 AM tomorrow");
		fifthMessage.setTimestamp("10:19 PM");
		fifthMessage.setMessageType("Group");
		fifthMessage.setDelivered(true);
		boolean fifthSent = whatsapp.sendMessage(fifthMessage);
		System.out.println(fifthSent);

		Message sixthMessage = new Message();
		sixthMessage.setMessageId(6);
		sixthMessage.setSender("Shankar");
		sixthMessage.setReceiver("Rakshitha");
		sixthMessage.setContent("Send me the Java code files");
		sixthMessage.setTimestamp("10:20 PM");
		sixthMessage.setMessageType("Text");
		sixthMessage.setDelivered(true);
		boolean sixthSent = whatsapp.sendMessage(sixthMessage);
		System.out.println(sixthSent);

		Message seventhMessage = new Message();
		seventhMessage.setMessageId(7);
		seventhMessage.setSender("Rakshitha");
		seventhMessage.setReceiver("Shankar");
		seventhMessage.setContent("Sent via email already");
		seventhMessage.setTimestamp("10:21 PM");
		seventhMessage.setMessageType("Text");
		seventhMessage.setDelivered(true);
		boolean seventhSent = whatsapp.sendMessage(seventhMessage);
		System.out.println(seventhSent);

		Message eighthMessage = new Message();
		eighthMessage.setMessageId(8);
		eighthMessage.setSender("Prasad");
		eighthMessage.setReceiver("Rakshitha");
		eighthMessage.setContent("Voice note: [recording] Good work!");
		eighthMessage.setTimestamp("10:22 PM");
		eighthMessage.setMessageType("Voice");
		eighthMessage.setDelivered(true);
		boolean eighthSent = whatsapp.sendMessage(eighthMessage);
		System.out.println(eighthSent);

		Message ninthMessage = new Message();
		ninthMessage.setMessageId(9);
		ninthMessage.setSender("Rakshitha");
		ninthMessage.setReceiver("Prasad");
		ninthMessage.setContent("Check this out");
		ninthMessage.setTimestamp("10:23 PM");
		ninthMessage.setMessageType("Photo");
		ninthMessage.setDelivered(true);
		boolean ninthSent = whatsapp.sendMessage(ninthMessage);
		System.out.println(ninthSent);

		Message tenthMessage = new Message();
		tenthMessage.setMessageId(10);
		tenthMessage.setSender("Team Lead");
		tenthMessage.setReceiver("Group Chat");
		tenthMessage.setContent("Daily standup cancelled today");
		tenthMessage.setTimestamp("10:24 PM");
		tenthMessage.setMessageType("Group");
		tenthMessage.setDelivered(true);
		boolean tenthSent = whatsapp.sendMessage(tenthMessage);
		System.out.println(tenthSent);

		Message eleventhMessage = new Message();
		eleventhMessage.setMessageId(11);
		eleventhMessage.setSender("Rakshitha");
		eleventhMessage.setReceiver("Shankar");
		eleventhMessage.setContent("Google project next?");
		eleventhMessage.setTimestamp("10:25 PM");
		eleventhMessage.setMessageType("Text");
		eleventhMessage.setDelivered(true);
		boolean eleventhSent = whatsapp.sendMessage(eleventhMessage);
		System.out.println(eleventhSent);

		Message twelfthMessage = new Message();
		twelfthMessage.setMessageId(12);
		twelfthMessage.setSender("Shankar");
		twelfthMessage.setReceiver("Rakshitha");
		twelfthMessage.setContent("Yes, 19 search results pattern");
		twelfthMessage.setTimestamp("10:26 PM");
		twelfthMessage.setMessageType("Text");
		twelfthMessage.setDelivered(true);
		boolean twelfthSent = whatsapp.sendMessage(twelfthMessage);
		System.out.println(twelfthSent);

		Message thirteenthMessage = new Message();
		thirteenthMessage.setMessageId(13);
		thirteenthMessage.setSender("Prasad");
		thirteenthMessage.setReceiver("Rakshitha");
		thirteenthMessage.setContent("Location: Starbucks Koramangala");
		thirteenthMessage.setTimestamp("10:27 PM");
		thirteenthMessage.setMessageType("Location");
		thirteenthMessage.setDelivered(true);
		boolean thirteenthSent = whatsapp.sendMessage(thirteenthMessage);
		System.out.println(thirteenthSent);

		Message fourteenthMessage = new Message();
		fourteenthMessage.setMessageId(14);
		fourteenthMessage.setSender("Rakshitha");
		fourteenthMessage.setReceiver("Prasad");
		fourteenthMessage.setContent("Coming in 15 mins");
		fourteenthMessage.setTimestamp("10:28 PM");
		fourteenthMessage.setMessageType("Text");
		fourteenthMessage.setDelivered(true);
		boolean fourteenthSent = whatsapp.sendMessage(fourteenthMessage);
		System.out.println(fourteenthSent);

		Message fifteenthMessage = new Message();
		fifteenthMessage.setMessageId(15);
		fifteenthMessage.setSender("Shankar");
		fifteenthMessage.setReceiver("Group Chat");
		fifteenthMessage.setContent("New project: Yahoo News Articles");
		fifteenthMessage.setTimestamp("10:29 PM");
		fifteenthMessage.setMessageType("Group");
		fifteenthMessage.setDelivered(true);
		boolean fifteenthSent = whatsapp.sendMessage(fifteenthMessage);
		System.out.println(fifteenthSent);

		Message sixteenthMessage = new Message();
		sixteenthMessage.setMessageId(16);
		sixteenthMessage.setSender("Rakshitha");
		sixteenthMessage.setReceiver("Shankar");
		sixteenthMessage.setContent("Got it! Starting now");
		sixteenthMessage.setTimestamp("10:30 PM");
		sixteenthMessage.setMessageType("Text");
		sixteenthMessage.setDelivered(true);
		boolean sixteenthSent = whatsapp.sendMessage(sixteenthMessage);
		System.out.println(sixteenthSent);

		Message seventeenthMessage = new Message();
		seventeenthMessage.setMessageId(17);
		seventeenthMessage.setSender("Prasad");
		seventeenthMessage.setReceiver("Rakshitha");
		seventeenthMessage.setContent("Video call?");
		seventeenthMessage.setTimestamp("10:31 PM");
		seventeenthMessage.setMessageType("Video Call");
		seventeenthMessage.setDelivered(true);
		boolean seventeenthSent = whatsapp.sendMessage(seventeenthMessage);
		System.out.println(seventeenthSent);

		Message eighteenthMessage = new Message();
		eighteenthMessage.setMessageId(18);
		eighteenthMessage.setSender("Rakshitha");
		eighteenthMessage.setReceiver("Prasad");
		eighteenthMessage.setContent("5 mins, finishing code");
		eighteenthMessage.setTimestamp("10:32 PM");
		eighteenthMessage.setMessageType("Text");
		eighteenthMessage.setDelivered(true);
		boolean eighteenthSent = whatsapp.sendMessage(eighteenthMessage);
		System.out.println(eighteenthSent);

		Message nineteenthMessage = new Message();
		nineteenthMessage.setMessageId(19);
		nineteenthMessage.setSender("Team Lead");
		nineteenthMessage.setReceiver("Group Chat");
		nineteenthMessage.setContent("Great progress everyone!");
		nineteenthMessage.setTimestamp("10:33 PM");
		nineteenthMessage.setMessageType("Group");
		nineteenthMessage.setDelivered(true);
		boolean nineteenthSent = whatsapp.sendMessage(nineteenthMessage);
		System.out.println(nineteenthSent);

		whatsapp.getMessageDetails();
	
		System.out.println("----Main Ended----");
	 }
}