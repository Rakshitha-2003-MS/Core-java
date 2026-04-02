class GraveyardExecutor {

    public static void main(String[] cementary) {

        Graveyard cityOldGraveyard = new Graveyard();
        cityOldGraveyard.setGraveyardId(2001);
        cityOldGraveyard.setName("City Old Graveyard");
        cityOldGraveyard.setLocation("Bangalore");
        cityOldGraveyard.setEstablishedYear(1850);
        cityOldGraveyard.setTotalGraves(1200);
        cityOldGraveyard.setHistoric(true);
        cityOldGraveyard.setNearChurch(true);

        System.out.println("The graveyard id is : " + cityOldGraveyard.getGraveyardId());
        System.out.println("The name is : " + cityOldGraveyard.getName());
        System.out.println("The location is : " + cityOldGraveyard.getLocation());
        System.out.println("The established year is : " + cityOldGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + cityOldGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + cityOldGraveyard.isHistoric());
        System.out.println("The near church status is : " + cityOldGraveyard.isNearChurch());
        System.out.println();

        Graveyard hillsideGraveyard = new Graveyard();
        hillsideGraveyard.setGraveyardId(2002);
        hillsideGraveyard.setName("Hillside Graveyard");
        hillsideGraveyard.setLocation("Mysuru");
        hillsideGraveyard.setEstablishedYear(1901);
        hillsideGraveyard.setTotalGraves(850);
        hillsideGraveyard.setHistoric(false);
        hillsideGraveyard.setNearChurch(false);

        System.out.println("The graveyard id is : " + hillsideGraveyard.getGraveyardId());
        System.out.println("The name is : " + hillsideGraveyard.getName());
        System.out.println("The location is : " + hillsideGraveyard.getLocation());
        System.out.println("The established year is : " + hillsideGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + hillsideGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + hillsideGraveyard.isHistoric());
        System.out.println("The near church status is : " + hillsideGraveyard.isNearChurch());
        System.out.println();

        Graveyard churchyardGraveyard = new Graveyard();
        churchyardGraveyard.setGraveyardId(2003);
        churchyardGraveyard.setName("Churchyard Graveyard");
        churchyardGraveyard.setLocation("Indiranagar, Bengaluru");
        churchyardGraveyard.setEstablishedYear(1880);
        churchyardGraveyard.setTotalGraves(600);
        churchyardGraveyard.setHistoric(true);
        churchyardGraveyard.setNearChurch(true);

        System.out.println("The graveyard id is : " + churchyardGraveyard.getGraveyardId());
        System.out.println("The name is : " + churchyardGraveyard.getName());
        System.out.println("The location is : " + churchyardGraveyard.getLocation());
        System.out.println("The established year is : " + churchyardGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + churchyardGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + churchyardGraveyard.isHistoric());
        System.out.println("The near church status is : " + churchyardGraveyard.isNearChurch());
        System.out.println();

        Graveyard ruralGraveyard = new Graveyard();
        ruralGraveyard.setGraveyardId(2004);
        ruralGraveyard.setName("Rural Graveyard");
        ruralGraveyard.setLocation("Village near Hassan");
        ruralGraveyard.setEstablishedYear(1920);
        ruralGraveyard.setTotalGraves(400);
        ruralGraveyard.setHistoric(false);
        ruralGraveyard.setNearChurch(true);

        System.out.println("The graveyard id is : " + ruralGraveyard.getGraveyardId());
        System.out.println("The name is : " + ruralGraveyard.getName());
        System.out.println("The location is : " + ruralGraveyard.getLocation());
        System.out.println("The established year is : " + ruralGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + ruralGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + ruralGraveyard.isHistoric());
        System.out.println("The near church status is : " + ruralGraveyard.isNearChurch());
        System.out.println();

        Graveyard memorialGraveyard = new Graveyard();
        memorialGraveyard.setGraveyardId(2005);
        memorialGraveyard.setName("Memorial Graveyard");
        memorialGraveyard.setLocation("Hyderabad");
        memorialGraveyard.setEstablishedYear(1955);
        memorialGraveyard.setTotalGraves(1500);
        memorialGraveyard.setHistoric(false);
        memorialGraveyard.setNearChurch(false);

        System.out.println("The graveyard id is : " + memorialGraveyard.getGraveyardId());
        System.out.println("The name is : " + memorialGraveyard.getName());
        System.out.println("The location is : " + memorialGraveyard.getLocation());
        System.out.println("The established year is : " + memorialGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + memorialGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + memorialGraveyard.isHistoric());
        System.out.println("The near church status is : " + memorialGraveyard.isNearChurch());
        System.out.println();

        Graveyard ancientGraveyard = new Graveyard();
        ancientGraveyard.setGraveyardId(2006);
        ancientGraveyard.setName("Ancient Graveyard");
        ancientGraveyard.setLocation("Hampi");
        ancientGraveyard.setEstablishedYear(1700);
        ancientGraveyard.setTotalGraves(300);
        ancientGraveyard.setHistoric(true);
        ancientGraveyard.setNearChurch(false);

        System.out.println("The graveyard id is : " + ancientGraveyard.getGraveyardId());
        System.out.println("The name is : " + ancientGraveyard.getName());
        System.out.println("The location is : " + ancientGraveyard.getLocation());
        System.out.println("The established year is : " + ancientGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + ancientGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + ancientGraveyard.isHistoric());
        System.out.println("The near church status is : " + ancientGraveyard.isNearChurch());
        System.out.println();

        Graveyard cemeteryGraveyard = new Graveyard();
        cemeteryGraveyard.setGraveyardId(2007);
        cemeteryGraveyard.setName("Cemetery Graveyard");
        cemeteryGraveyard.setLocation("Chennai");
        cemeteryGraveyard.setEstablishedYear(1910);
        cemeteryGraveyard.setTotalGraves(2000);
        cemeteryGraveyard.setHistoric(true);
        cemeteryGraveyard.setNearChurch(false);

        System.out.println("The graveyard id is : " + cemeteryGraveyard.getGraveyardId());
        System.out.println("The name is : " + cemeteryGraveyard.getName());
        System.out.println("The location is : " + cemeteryGraveyard.getLocation());
        System.out.println("The established year is : " + cemeteryGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + cemeteryGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + cemeteryGraveyard.isHistoric());
        System.out.println("The near church status is : " + cemeteryGraveyard.isNearChurch());
        System.out.println();

        Graveyard armyGraveyard = new Graveyard();
        armyGraveyard.setGraveyardId(2008);
        armyGraveyard.setName("Army Graveyard");
        armyGraveyard.setLocation("Pune");
        armyGraveyard.setEstablishedYear(1860);
        armyGraveyard.setTotalGraves(500);
        armyGraveyard.setHistoric(true);
        armyGraveyard.setNearChurch(false);

        System.out.println("The graveyard id is : " + armyGraveyard.getGraveyardId());
        System.out.println("The name is : " + armyGraveyard.getName());
        System.out.println("The location is : " + armyGraveyard.getLocation());
        System.out.println("The established year is : " + armyGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + armyGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + armyGraveyard.isHistoric());
        System.out.println("The near church status is : " + armyGraveyard.isNearChurch());
        System.out.println();

        Graveyard colonialGraveyard = new Graveyard();
        colonialGraveyard.setGraveyardId(2009);
        colonialGraveyard.setName("Colonial Graveyard");
        colonialGraveyard.setLocation("Kolkata");
        colonialGraveyard.setEstablishedYear(1790);
        colonialGraveyard.setTotalGraves(700);
        colonialGraveyard.setHistoric(true);
        colonialGraveyard.setNearChurch(true);

        System.out.println("The graveyard id is : " + colonialGraveyard.getGraveyardId());
        System.out.println("The name is : " + colonialGraveyard.getName());
        System.out.println("The location is : " + colonialGraveyard.getLocation());
        System.out.println("The established year is : " + colonialGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + colonialGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + colonialGraveyard.isHistoric());
        System.out.println("The near church status is : " + colonialGraveyard.isNearChurch());
        System.out.println();

        Graveyard modernGraveyard = new Graveyard();
        modernGraveyard.setGraveyardId(2010);
        modernGraveyard.setName("Modern Graveyard");
        modernGraveyard.setLocation("Gurgaon");
        modernGraveyard.setEstablishedYear(2000);
        modernGraveyard.setTotalGraves(900);
        modernGraveyard.setHistoric(false);
        modernGraveyard.setNearChurch(false);

        System.out.println("The graveyard id is : " + modernGraveyard.getGraveyardId());
        System.out.println("The name is : " + modernGraveyard.getName());
        System.out.println("The location is : " + modernGraveyard.getLocation());
        System.out.println("The established year is : " + modernGraveyard.getEstablishedYear());
        System.out.println("The total graves is : " + modernGraveyard.getTotalGraves());
        System.out.println("The historic status is : " + modernGraveyard.isHistoric());
        System.out.println("The near church status is : " + modernGraveyard.isNearChurch());
    }
}