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
    }
}
