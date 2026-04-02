class BroadCastDetailsExecutor {

    public static void main(String[] teleCommune) {

        BroadCastDetails news1 = new BroadCastDetails();
        news1.setBroadcastId(7001);
        news1.setChannelName("BBC News");
        news1.setProgramName("World News Hour");
        news1.setCategory("News");
        news1.setStartTime("20:00");
        news1.setDuration("60 min");
        news1.setLive(true);

        System.out.println("The broadcast id is : " + news1.getBroadcastId());
        System.out.println("The channel name is : " + news1.getChannelName());
        System.out.println("The program name is : " + news1.getProgramName());
        System.out.println("The category is : " + news1.getCategory());
        System.out.println("The start time is : " + news1.getStartTime());
        System.out.println("The duration is : " + news1.getDuration());
        System.out.println("The live status is : " + news1.isLive());
        System.out.println();

        BroadCastDetails sports1 = new BroadCastDetails();
        sports1.setBroadcastId(7002);
        sports1.setChannelName("Star Sports");
        sports1.setProgramName("Cricket Live Match");
        sports1.setCategory("Sports");
        sports1.setStartTime("15:30");
        sports1.setDuration("180 min");
        sports1.setLive(true);

        System.out.println("The broadcast id is : " + sports1.getBroadcastId());
        System.out.println("The channel name is : " + sports1.getChannelName());
        System.out.println("The program name is : " + sports1.getProgramName());
        System.out.println("The category is : " + sports1.getCategory());
        System.out.println("The start time is : " + sports1.getStartTime());
        System.out.println("The duration is : " + sports1.getDuration());
        System.out.println("The live status is : " + sports1.isLive());
        System.out.println();

        BroadCastDetails movie1 = new BroadCastDetails();
        movie1.setBroadcastId(7003);
        movie1.setChannelName("Sony Movies");
        movie1.setProgramName("Action Blockbuster");
        movie1.setCategory("Entertainment");
        movie1.setStartTime("21:00");
        movie1.setDuration("120 min");
        movie1.setLive(false);

        System.out.println("The broadcast id is : " + movie1.getBroadcastId());
        System.out.println("The channel name is : " + movie1.getChannelName());
        System.out.println("The program name is : " + movie1.getProgramName());
        System.out.println("The category is : " + movie1.getCategory());
        System.out.println("The start time is : " + movie1.getStartTime());
        System.out.println("The duration is : " + movie1.getDuration());
        System.out.println("The live status is : " + movie1.isLive());
        System.out.println();

        BroadCastDetails music1 = new BroadCastDetails();
        music1.setBroadcastId(7004);
        music1.setChannelName("9XM");
        music1.setProgramName("Top Music Countdown");
        music1.setCategory("Music");
        music1.setStartTime("18:00");
        music1.setDuration("45 min");
        music1.setLive(false);

        System.out.println("The broadcast id is : " + music1.getBroadcastId());
        System.out.println("The channel name is : " + music1.getChannelName());
        System.out.println("The program name is : " + music1.getProgramName());
        System.out.println("The category is : " + music1.getCategory());
        System.out.println("The start time is : " + music1.getStartTime());
        System.out.println("The duration is : " + music1.getDuration());
        System.out.println("The live status is : " + music1.isLive());
        System.out.println();

        BroadCastDetails kids1 = new BroadCastDetails();
        kids1.setBroadcastId(7005);
        kids1.setChannelName("Cartoon Network");
        kids1.setProgramName("Cartoon Fun Hour");
        kids1.setCategory("Kids");
        kids1.setStartTime("10:00");
        kids1.setDuration("30 min");
        kids1.setLive(false);

        System.out.println("The broadcast id is : " + kids1.getBroadcastId());
        System.out.println("The channel name is : " + kids1.getChannelName());
        System.out.println("The program name is : " + kids1.getProgramName());
        System.out.println("The category is : " + kids1.getCategory());
        System.out.println("The start time is : " + kids1.getStartTime());
        System.out.println("The duration is : " + kids1.getDuration());
        System.out.println("The live status is : " + kids1.isLive());
        System.out.println();

        BroadCastDetails reality1 = new BroadCastDetails();
        reality1.setBroadcastId(7006);
        reality1.setChannelName("Colors TV");
        reality1.setProgramName("Reality Show Grand Finale");
        reality1.setCategory("Reality");
        reality1.setStartTime("22:00");
        reality1.setDuration("120 min");
        reality1.setLive(true);

        System.out.println("The broadcast id is : " + reality1.getBroadcastId());
        System.out.println("The channel name is : " + reality1.getChannelName());
        System.out.println("The program name is : " + reality1.getProgramName());
        System.out.println("The category is : " + reality1.getCategory());
        System.out.println("The start time is : " + reality1.getStartTime());
        System.out.println("The duration is : " + reality1.getDuration());
        System.out.println("The live status is : " + reality1.isLive());
        System.out.println();

        BroadCastDetails documentary1 = new BroadCastDetails();
        documentary1.setBroadcastId(7007);
        documentary1.setChannelName("Discovery Channel");
        documentary1.setProgramName("Wildlife Documentary");
        documentary1.setCategory("Documentary");
        documentary1.setStartTime("20:30");
        documentary1.setDuration("45 min");
        documentary1.setLive(false);

        System.out.println("The broadcast id is : " + documentary1.getBroadcastId());
        System.out.println("The channel name is : " + documentary1.getChannelName());
        System.out.println("The program name is : " + documentary1.getProgramName());
        System.out.println("The category is : " + documentary1.getCategory());
        System.out.println("The start time is : " + documentary1.getStartTime());
        System.out.println("The duration is : " + documentary1.getDuration());
        System.out.println("The live status is : " + documentary1.isLive());
        System.out.println();

        BroadCastDetails news2 = new BroadCastDetails();
        news2.setBroadcastId(7008);
        news2.setChannelName("CNN International");
        news2.setProgramName("Breaking News Special");
        news2.setCategory("News");
        news2.setStartTime("13:00");
        news2.setDuration("30 min");
        news2.setLive(true);

        System.out.println("The broadcast id is : " + news2.getBroadcastId());
        System.out.println("The channel name is : " + news2.getChannelName());
        System.out.println("The program name is : " + news2.getProgramName());
        System.out.println("The category is : " + news2.getCategory());
        System.out.println("The start time is : " + news2.getStartTime());
        System.out.println("The duration is : " + news2.getDuration());
        System.out.println("The live status is : " + news2.isLive());
        System.out.println();

        BroadCastDetails comedy1 = new BroadCastDetails();
        comedy1.setBroadcastId(7009);
        comedy1.setChannelName("Comedy Central");
        comedy1.setProgramName("Sitcom Night");
        comedy1.setCategory("Comedy");
        comedy1.setStartTime("21:30");
        comedy1.setDuration("60 min");
        comedy1.setLive(false);

        System.out.println("The broadcast id is : " + comedy1.getBroadcastId());
        System.out.println("The channel name is : " + comedy1.getChannelName());
        System.out.println("The program name is : " + comedy1.getProgramName());
        System.out.println("The category is : " + comedy1.getCategory());
        System.out.println("The start time is : " + comedy1.getStartTime());
        System.out.println("The duration is : " + comedy1.getDuration());
        System.out.println("The live status is : " + comedy1.isLive());
        System.out.println();

        BroadCastDetails techShow1 = new BroadCastDetails();
        techShow1.setBroadcastId(7010);
        techShow1.setChannelName("TechTV");
        techShow1.setProgramName("Tech Review Live");
        techShow1.setCategory("Technology");
        techShow1.setStartTime("19:00");
        techShow1.setDuration("45 min");
        techShow1.setLive(true);

        System.out.println("The broadcast id is : " + techShow1.getBroadcastId());
        System.out.println("The channel name is : " + techShow1.getChannelName());
        System.out.println("The program name is : " + techShow1.getProgramName());
        System.out.println("The category is : " + techShow1.getCategory());
        System.out.println("The start time is : " + techShow1.getStartTime());
        System.out.println("The duration is : " + techShow1.getDuration());
        System.out.println("The live status is : " + techShow1.isLive());
    }
}