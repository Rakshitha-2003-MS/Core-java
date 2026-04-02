class NasaExecutor {

    public static void main(String[] nasa) {

        Nasa nasaApollo11 = new Nasa();
        nasaApollo11.setMissionId(2001);
        nasaApollo11.setMissionName("Apollo 11");
        nasaApollo11.setDestination("Moon");
        nasaApollo11.setLaunchYear("1969");
        nasaApollo11.setCrewed(true);
        nasaApollo11.setVehicle("Saturn V");
        nasaApollo11.setOperational(false);

        System.out.println("The mission id is : " + nasaApollo11.getMissionId());
        System.out.println("The mission name is : " + nasaApollo11.getMissionName());
        System.out.println("The destination is : " + nasaApollo11.getDestination());
        System.out.println("The launch year is : " + nasaApollo11.getLaunchYear());
        System.out.println("The crewed status is : " + nasaApollo11.isCrewed());
        System.out.println("The vehicle is : " + nasaApollo11.getVehicle());
        System.out.println("The operational status is : " + nasaApollo11.isOperational());
        System.out.println();

        Nasa nasaHubble = new Nasa();
        nasaHubble.setMissionId(2002);
        nasaHubble.setMissionName("Hubble Space Telescope");
        nasaHubble.setDestination("Low Earth Orbit");
        nasaHubble.setLaunchYear("1990");
        nasaHubble.setCrewed(false);
        nasaHubble.setVehicle("Space Shuttle Discovery");
        nasaHubble.setOperational(true);

        System.out.println("The mission id is : " + nasaHubble.getMissionId());
        System.out.println("The mission name is : " + nasaHubble.getMissionName());
        System.out.println("The destination is : " + nasaHubble.getDestination());
        System.out.println("The launch year is : " + nasaHubble.getLaunchYear());
        System.out.println("The crewed status is : " + nasaHubble.isCrewed());
        System.out.println("The vehicle is : " + nasaHubble.getVehicle());
        System.out.println("The operational status is : " + nasaHubble.isOperational());
        System.out.println();

        Nasa nasaCuriosity = new Nasa();
        nasaCuriosity.setMissionId(2003);
        nasaCuriosity.setMissionName("Curiosity Rover");
        nasaCuriosity.setDestination("Mars");
        nasaCuriosity.setLaunchYear("2011");
        nasaCuriosity.setCrewed(false);
        nasaCuriosity.setVehicle("Atlas V");
        nasaCuriosity.setOperational(true);

        System.out.println("The mission id is : " + nasaCuriosity.getMissionId());
        System.out.println("The mission name is : " + nasaCuriosity.getMissionName());
        System.out.println("The destination is : " + nasaCuriosity.getDestination());
        System.out.println("The launch year is : " + nasaCuriosity.getLaunchYear());
        System.out.println("The crewed status is : " + nasaCuriosity.isCrewed());
        System.out.println("The vehicle is : " + nasaCuriosity.getVehicle());
        System.out.println("The operational status is : " + nasaCuriosity.isOperational());
        System.out.println();

        Nasa nasaPerseverance = new Nasa();
        nasaPerseverance.setMissionId(2004);
        nasaPerseverance.setMissionName("Perseverance Rover");
        nasaPerseverance.setDestination("Mars");
        nasaPerseverance.setLaunchYear("2020");
        nasaPerseverance.setCrewed(false);
        nasaPerseverance.setVehicle("Atlas V");
        nasaPerseverance.setOperational(true);

        System.out.println("The mission id is : " + nasaPerseverance.getMissionId());
        System.out.println("The mission name is : " + nasaPerseverance.getMissionName());
        System.out.println("The destination is : " + nasaPerseverance.getDestination());
        System.out.println("The launch year is : " + nasaPerseverance.getLaunchYear());
        System.out.println("The crewed status is : " + nasaPerseverance.isCrewed());
        System.out.println("The vehicle is : " + nasaPerseverance.getVehicle());
        System.out.println("The operational status is : " + nasaPerseverance.isOperational());
        System.out.println();

        Nasa nasaJuno = new Nasa();
        nasaJuno.setMissionId(2005);
        nasaJuno.setMissionName("Juno Mission");
        nasaJuno.setDestination("Jupiter");
        nasaJuno.setLaunchYear("2011");
        nasaJuno.setCrewed(false);
        nasaJuno.setVehicle("Atlas V");
        nasaJuno.setOperational(true);

        System.out.println("The mission id is : " + nasaJuno.getMissionId());
        System.out.println("The mission name is : " + nasaJuno.getMissionName());
        System.out.println("The destination is : " + nasaJuno.getDestination());
        System.out.println("The launch year is : " + nasaJuno.getLaunchYear());
        System.out.println("The crewed status is : " + nasaJuno.isCrewed());
        System.out.println("The vehicle is : " + nasaJuno.getVehicle());
        System.out.println("The operational status is : " + nasaJuno.isOperational());
        System.out.println();

        Nasa nasaVoyager2 = new Nasa();
        nasaVoyager2.setMissionId(2006);
        nasaVoyager2.setMissionName("Voyager 2");
        nasaVoyager2.setDestination("Interstellar Space");
        nasaVoyager2.setLaunchYear("1977");
        nasaVoyager2.setCrewed(false);
        nasaVoyager2.setVehicle("Titan IIIE");
        nasaVoyager2.setOperational(true);

        System.out.println("The mission id is : " + nasaVoyager2.getMissionId());
        System.out.println("The mission name is : " + nasaVoyager2.getMissionName());
        System.out.println("The destination is : " + nasaVoyager2.getDestination());
        System.out.println("The launch year is : " + nasaVoyager2.getLaunchYear());
        System.out.println("The crewed status is : " + nasaVoyager2.isCrewed());
        System.out.println("The vehicle is : " + nasaVoyager2.getVehicle());
        System.out.println("The operational status is : " + nasaVoyager2.isOperational());
        System.out.println();

        Nasa nasaNewHorizons = new Nasa();
        nasaNewHorizons.setMissionId(2007);
        nasaNewHorizons.setMissionName("New Horizons");
        nasaNewHorizons.setDestination("Pluto and Kuiper Belt");
        nasaNewHorizons.setLaunchYear("2006");
        nasaNewHorizons.setCrewed(false);
        nasaNewHorizons.setVehicle("Atlas V");
        nasaNewHorizons.setOperational(true);

        System.out.println("The mission id is : " + nasaNewHorizons.getMissionId());
        System.out.println("The mission name is : " + nasaNewHorizons.getMissionName());
        System.out.println("The destination is : " + nasaNewHorizons.getDestination());
        System.out.println("The launch year is : " + nasaNewHorizons.getLaunchYear());
        System.out.println("The crewed status is : " + nasaNewHorizons.isCrewed());
        System.out.println("The vehicle is : " + nasaNewHorizons.getVehicle());
        System.out.println("The operational status is : " + nasaNewHorizons.isOperational());
        System.out.println();

        Nasa nasaArtemis1 = new Nasa();
        nasaArtemis1.setMissionId(2008);
        nasaArtemis1.setMissionName("Artemis 1");
        nasaArtemis1.setDestination("Moon (Orbit)");
        nasaArtemis1.setLaunchYear("2022");
        nasaArtemis1.setCrewed(false);
        nasaArtemis1.setVehicle("Space Launch System");
        nasaArtemis1.setOperational(false);

        System.out.println("The mission id is : " + nasaArtemis1.getMissionId());
        System.out.println("The mission name is : " + nasaArtemis1.getMissionName());
        System.out.println("The destination is : " + nasaArtemis1.getDestination());
        System.out.println("The launch year is : " + nasaArtemis1.getLaunchYear());
        System.out.println("The crewed status is : " + nasaArtemis1.isCrewed());
        System.out.println("The vehicle is : " + nasaArtemis1.getVehicle());
        System.out.println("The operational status is : " + nasaArtemis1.isOperational());
        System.out.println();

        Nasa nasaJamesWebb = new Nasa();
        nasaJamesWebb.setMissionId(2009);
        nasaJamesWebb.setMissionName("James Webb Space Telescope");
        nasaJamesWebb.setDestination("Sun–Earth L2 Orbit");
        nasaJamesWebb.setLaunchYear("2021");
        nasaJamesWebb.setCrewed(false);
        nasaJamesWebb.setVehicle("Ariane 5");
        nasaJamesWebb.setOperational(true);

        System.out.println("The mission id is : " + nasaJamesWebb.getMissionId());
        System.out.println("The mission name is : " + nasaJamesWebb.getMissionName());
        System.out.println("The destination is : " + nasaJamesWebb.getDestination());
        System.out.println("The launch year is : " + nasaJamesWebb.getLaunchYear());
        System.out.println("The crewed status is : " + nasaJamesWebb.isCrewed());
        System.out.println("The vehicle is : " + nasaJamesWebb.getVehicle());
        System.out.println("The operational status is : " + nasaJamesWebb.isOperational());
        System.out.println();

        Nasa nasaCassini = new Nasa();
        nasaCassini.setMissionId(2010);
        nasaCassini.setMissionName("Cassini–Huygens");
        nasaCassini.setDestination("Saturn System");
        nasaCassini.setLaunchYear("1997");
        nasaCassini.setCrewed(false);
        nasaCassini.setVehicle("Titan IVB");
        nasaCassini.setOperational(false);

        System.out.println("The mission id is : " + nasaCassini.getMissionId());
        System.out.println("The mission name is : " + nasaCassini.getMissionName());
        System.out.println("The destination is : " + nasaCassini.getDestination());
        System.out.println("The launch year is : " + nasaCassini.getLaunchYear());
        System.out.println("The crewed status is : " + nasaCassini.isCrewed());
        System.out.println("The vehicle is : " + nasaCassini.getVehicle());
        System.out.println("The operational status is : " + nasaCassini.isOperational());
    }
}