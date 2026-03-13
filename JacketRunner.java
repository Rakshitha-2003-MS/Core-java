class JacketRunner {

    public static void main(String[] args) {
	
		System.out.println("------ Default Constructor Jacket ------\n");

		Jacket winterJacket = new Jacket();
		winterJacket.brand = "Puma";
		winterJacket.color = "Black";
		winterJacket.size = "L";
		winterJacket.price = 2500;
		winterJacket.waterproof = true;

		System.out.println("Jacket brand is: " + winterJacket.brand);
		System.out.println("Jacket color is: " + winterJacket.color);
		System.out.println("Jacket size is: " + winterJacket.size);
		System.out.println("Jacket price is: " + winterJacket.price);
		System.out.println("Waterproof: " + winterJacket.waterproof);


		Jacket rainJacket = new Jacket();
		rainJacket.brand = "Nike";
		rainJacket.color = "Blue";
		rainJacket.size = "M";
		rainJacket.price = 2200;
		rainJacket.waterproof = true;

		System.out.println("Jacket brand is: " + rainJacket.brand);
		System.out.println("Jacket color is: " + rainJacket.color);
		System.out.println("Jacket size is: " + rainJacket.size);
		System.out.println("Jacket price is: " + rainJacket.price);
		System.out.println("Waterproof: " + rainJacket.waterproof);


		Jacket bikerJacket = new Jacket();
		bikerJacket.brand = "Levis";
		bikerJacket.color = "Brown";
		bikerJacket.size = "L";
		bikerJacket.price = 3200;
		bikerJacket.waterproof = false;

		System.out.println("Jacket brand is: " + bikerJacket.brand);
		System.out.println("Jacket color is: " + bikerJacket.color);
		System.out.println("Jacket size is: " + bikerJacket.size);
		System.out.println("Jacket price is: " + bikerJacket.price);
		System.out.println("Waterproof: " + bikerJacket.waterproof);


		Jacket trekkingJacket = new Jacket();
		trekkingJacket.brand = "Woodland";
		trekkingJacket.color = "Green";
		trekkingJacket.size = "XL";
		trekkingJacket.price = 3500;
		trekkingJacket.waterproof = true;

		System.out.println("Jacket brand is: " + trekkingJacket.brand);
		System.out.println("Jacket color is: " + trekkingJacket.color);
		System.out.println("Jacket size is: " + trekkingJacket.size);
		System.out.println("Jacket price is: " + trekkingJacket.price);
		System.out.println("Waterproof: " + trekkingJacket.waterproof);


		Jacket casualJacket = new Jacket();
		casualJacket.brand = "Zara";
		casualJacket.color = "Grey";
		casualJacket.size = "M";
		casualJacket.price = 2600;
		casualJacket.waterproof = false;

		System.out.println("Jacket brand is: " + casualJacket.brand);
		System.out.println("Jacket color is: " + casualJacket.color);
		System.out.println("Jacket size is: " + casualJacket.size);
		System.out.println("Jacket price is: " + casualJacket.price);
		System.out.println("Waterproof: " + casualJacket.waterproof);


		Jacket sportsJacket = new Jacket();
		sportsJacket.brand = "Adidas";
		sportsJacket.color = "Red";
		sportsJacket.size = "L";
		sportsJacket.price = 2800;
		sportsJacket.waterproof = true;

		System.out.println("Jacket brand is: " + sportsJacket.brand);
		System.out.println("Jacket color is: " + sportsJacket.color);
		System.out.println("Jacket size is: " + sportsJacket.size);
		System.out.println("Jacket price is: " + sportsJacket.price);
		System.out.println("Waterproof: " + sportsJacket.waterproof);


		Jacket travelJacket = new Jacket();
		travelJacket.brand = "Columbia";
		travelJacket.color = "Navy";
		travelJacket.size = "XL";
		travelJacket.price = 4200;
		travelJacket.waterproof = true;

		System.out.println("Jacket brand is: " + travelJacket.brand);
		System.out.println("Jacket color is: " + travelJacket.color);
		System.out.println("Jacket size is: " + travelJacket.size);
		System.out.println("Jacket price is: " + travelJacket.price);
		System.out.println("Waterproof: " + travelJacket.waterproof);


		Jacket denimJacket = new Jacket();
		denimJacket.brand = "Wrangler";
		denimJacket.color = "Blue";
		denimJacket.size = "L";
		denimJacket.price = 3000;
		denimJacket.waterproof = false;

		System.out.println("Jacket brand is: " + denimJacket.brand);
		System.out.println("Jacket color is: " + denimJacket.color);
		System.out.println("Jacket size is: " + denimJacket.size);
		System.out.println("Jacket price is: " + denimJacket.price);
		System.out.println("Waterproof: " + denimJacket.waterproof);


		Jacket hoodieJacket = new Jacket();
		hoodieJacket.brand = "H&M";
		hoodieJacket.color = "Black";
		hoodieJacket.size = "M";
		hoodieJacket.price = 1900;
		hoodieJacket.waterproof = false;

		System.out.println("Jacket brand is: " + hoodieJacket.brand);
		System.out.println("Jacket color is: " + hoodieJacket.color);
		System.out.println("Jacket size is: " + hoodieJacket.size);
		System.out.println("Jacket price is: " + hoodieJacket.price);
		System.out.println("Waterproof: " + hoodieJacket.waterproof);


		Jacket skiJacket = new Jacket();
		skiJacket.brand = "NorthFace";
		skiJacket.color = "White";
		skiJacket.size = "XL";
		skiJacket.price = 6000;
		skiJacket.waterproof = true;

		System.out.println("Jacket brand is: " + skiJacket.brand);
		System.out.println("Jacket color is: " + skiJacket.color);
		System.out.println("Jacket size is: " + skiJacket.size);
		System.out.println("Jacket price is: " + skiJacket.price);
		System.out.println("Waterproof: " + skiJacket.waterproof);


		System.out.println("\n------ Parameterized Constructor Jacket ------");

		Jacket pumaWinterJacket = new Jacket("Puma","Black","L",2500,true);
		System.out.println("Jacket brand is: " + pumaWinterJacket.brand);
		System.out.println("Jacket color is: " + pumaWinterJacket.color);
		System.out.println("Jacket size is: " + pumaWinterJacket.size);
		System.out.println("Jacket price is: " + pumaWinterJacket.price);
		System.out.println("Waterproof: " + pumaWinterJacket.waterproof);

		Jacket nikeRainJacket = new Jacket("Nike","Blue","M",2200,true);
		System.out.println("Jacket brand is: " + nikeRainJacket.brand);
		System.out.println("Jacket color is: " + nikeRainJacket.color);
		System.out.println("Jacket size is: " + nikeRainJacket.size);
		System.out.println("Jacket price is: " + nikeRainJacket.price);
		System.out.println("Waterproof: " + nikeRainJacket.waterproof);

		Jacket levisBikerJacket = new Jacket("Levis","Brown","L",3200,false);
		System.out.println("Jacket brand is: " + levisBikerJacket.brand);
		System.out.println("Jacket color is: " + levisBikerJacket.color);
		System.out.println("Jacket size is: " + levisBikerJacket.size);
		System.out.println("Jacket price is: " + levisBikerJacket.price);
		System.out.println("Waterproof: " + levisBikerJacket.waterproof);

		Jacket woodlandTrekkingJacket = new Jacket("Woodland","Green","XL",3500,true);
		System.out.println("Jacket brand is: " + woodlandTrekkingJacket.brand);
		System.out.println("Jacket color is: " + woodlandTrekkingJacket.color);
		System.out.println("Jacket size is: " + woodlandTrekkingJacket.size);
		System.out.println("Jacket price is: " + woodlandTrekkingJacket.price);
		System.out.println("Waterproof: " + woodlandTrekkingJacket.waterproof);

		Jacket zaraCasualJacket = new Jacket("Zara","Grey","M",2600,false);
		System.out.println("Jacket brand is: " + zaraCasualJacket.brand);
		System.out.println("Jacket color is: " + zaraCasualJacket.color);
		System.out.println("Jacket size is: " + zaraCasualJacket.size);
		System.out.println("Jacket price is: " + zaraCasualJacket.price);
		System.out.println("Waterproof: " + zaraCasualJacket.waterproof);

		Jacket adidasSportsJacket = new Jacket("Adidas","Red","L",2800,true);
		System.out.println("Jacket brand is: " + adidasSportsJacket.brand);
		System.out.println("Jacket color is: " + adidasSportsJacket.color);
		System.out.println("Jacket size is: " + adidasSportsJacket.size);
		System.out.println("Jacket price is: " + adidasSportsJacket.price);
		System.out.println("Waterproof: " + adidasSportsJacket.waterproof);

		Jacket columbiaTravelJacket = new Jacket("Columbia","Navy","XL",4200,true);
		System.out.println("Jacket brand is: " + columbiaTravelJacket.brand);
		System.out.println("Jacket color is: " + columbiaTravelJacket.color);
		System.out.println("Jacket size is: " + columbiaTravelJacket.size);
		System.out.println("Jacket price is: " + columbiaTravelJacket.price);
		System.out.println("Waterproof: " + columbiaTravelJacket.waterproof);

		Jacket wranglerDenimJacket = new Jacket("Wrangler","Blue","L",3000,false);
		System.out.println("Jacket brand is: " + wranglerDenimJacket.brand);
		System.out.println("Jacket color is: " + wranglerDenimJacket.color);
		System.out.println("Jacket size is: " + wranglerDenimJacket.size);
		System.out.println("Jacket price is: " + wranglerDenimJacket.price);
		System.out.println("Waterproof: " + wranglerDenimJacket.waterproof);

		Jacket hmHoodieJacket = new Jacket("H&M","Black","M",1900,false);
		System.out.println("Jacket brand is: " + hmHoodieJacket.brand);
		System.out.println("Jacket color is: " + hmHoodieJacket.color);
		System.out.println("Jacket size is: " + hmHoodieJacket.size);
		System.out.println("Jacket price is: " + hmHoodieJacket.price);
		System.out.println("Waterproof: " + hmHoodieJacket.waterproof);

		Jacket northFaceSkiJacket = new Jacket("NorthFace","White","XL",6000,true);
		System.out.println("Jacket brand is: " + northFaceSkiJacket.brand);
		System.out.println("Jacket color is: " + northFaceSkiJacket.color);
		System.out.println("Jacket size is: " + northFaceSkiJacket.size);
		System.out.println("Jacket price is: " + northFaceSkiJacket.price);
		System.out.println("Waterproof: " + northFaceSkiJacket.waterproof);

		Jacket campusDailyJacket = new Jacket("Campus","Grey","L",2100,false);
		System.out.println("Jacket brand is: " + campusDailyJacket.brand);
		System.out.println("Jacket color is: " + campusDailyJacket.color);
		System.out.println("Jacket size is: " + campusDailyJacket.size);
		System.out.println("Jacket price is: " + campusDailyJacket.price);
		System.out.println("Waterproof: " + campusDailyJacket.waterproof);

		Jacket roadsterStreetJacket = new Jacket("Roadster","Black","M",2000,false);
		System.out.println("Jacket brand is: " + roadsterStreetJacket.brand);
		System.out.println("Jacket color is: " + roadsterStreetJacket.color);
		System.out.println("Jacket size is: " + roadsterStreetJacket.size);
		System.out.println("Jacket price is: " + roadsterStreetJacket.price);
		System.out.println("Waterproof: " + roadsterStreetJacket.waterproof);

		Jacket allenSollyOfficeJacket = new Jacket("AllenSolly","Navy","L",3100,false);
		System.out.println("Jacket brand is: " + allenSollyOfficeJacket.brand);
		System.out.println("Jacket color is: " + allenSollyOfficeJacket.color);
		System.out.println("Jacket size is: " + allenSollyOfficeJacket.size);
		System.out.println("Jacket price is: " + allenSollyOfficeJacket.price);
		System.out.println("Waterproof: " + allenSollyOfficeJacket.waterproof);

		Jacket jackJonesLeatherJacket = new Jacket("JackJones","Brown","XL",4500,false);
		System.out.println("Jacket brand is: " + jackJonesLeatherJacket.brand);
		System.out.println("Jacket color is: " + jackJonesLeatherJacket.color);
		System.out.println("Jacket size is: " + jackJonesLeatherJacket.size);
		System.out.println("Jacket price is: " + jackJonesLeatherJacket.price);
		System.out.println("Waterproof: " + jackJonesLeatherJacket.waterproof);

		Jacket reebokRunningJacket = new Jacket("Reebok","Blue","M",2300,true);
		System.out.println("Jacket brand is: " + reebokRunningJacket.brand);
		System.out.println("Jacket color is: " + reebokRunningJacket.color);
		System.out.println("Jacket size is: " + reebokRunningJacket.size);
		System.out.println("Jacket price is: " + reebokRunningJacket.price);
		System.out.println("Waterproof: " + reebokRunningJacket.waterproof);

		Jacket decathlonCyclingJacket = new Jacket("Decathlon","Yellow","L",2400,true);
		System.out.println("Jacket brand is: " + decathlonCyclingJacket.brand);
		System.out.println("Jacket color is: " + decathlonCyclingJacket.color);
		System.out.println("Jacket size is: " + decathlonCyclingJacket.size);
		System.out.println("Jacket price is: " + decathlonCyclingJacket.price);
		System.out.println("Waterproof: " + decathlonCyclingJacket.waterproof);

		Jacket quechuaHikingJacket = new Jacket("Quechua","Green","XL",3800,true);
		System.out.println("Jacket brand is: " + quechuaHikingJacket.brand);
		System.out.println("Jacket color is: " + quechuaHikingJacket.color);
		System.out.println("Jacket size is: " + quechuaHikingJacket.size);
		System.out.println("Jacket price is: " + quechuaHikingJacket.price);
		System.out.println("Waterproof: " + quechuaHikingJacket.waterproof);

		Jacket columbiaSnowJacket = new Jacket("Columbia","White","XL",5200,true);
		System.out.println("Jacket brand is: " + columbiaSnowJacket.brand);
		System.out.println("Jacket color is: " + columbiaSnowJacket.color);
		System.out.println("Jacket size is: " + columbiaSnowJacket.size);
		System.out.println("Jacket price is: " + columbiaSnowJacket.price);
		System.out.println("Waterproof: " + columbiaSnowJacket.waterproof);

		Jacket underArmourTrainingJacket = new Jacket("UnderArmour","Black","M",3400,false);
		System.out.println("Jacket brand is: " + underArmourTrainingJacket.brand);
		System.out.println("Jacket color is: " + underArmourTrainingJacket.color);
		System.out.println("Jacket size is: " + underArmourTrainingJacket.size);
		System.out.println("Jacket price is: " + underArmourTrainingJacket.price);
		System.out.println("Waterproof: " + underArmourTrainingJacket.waterproof);

		Jacket nikeGymJacket = new Jacket("Nike","Grey","L",2800,false);
		System.out.println("Jacket brand is: " + nikeGymJacket.brand);
		System.out.println("Jacket color is: " + nikeGymJacket.color);
		System.out.println("Jacket size is: " + nikeGymJacket.size);
		System.out.println("Jacket price is: " + nikeGymJacket.price);
		System.out.println("Waterproof: " + nikeGymJacket.waterproof);

		Jacket zaraTravelJacket = new Jacket("Zara","Beige","L",3600,false);
		System.out.println("Jacket brand is: " + zaraTravelJacket.brand);
		System.out.println("Jacket color is: " + zaraTravelJacket.color);
		System.out.println("Jacket size is: " + zaraTravelJacket.size);
		System.out.println("Jacket price is: " + zaraTravelJacket.price);
		System.out.println("Waterproof: " + zaraTravelJacket.waterproof);

		Jacket pumaWinterWearJacket = new Jacket("Puma","Maroon","XL",3900,true);
		System.out.println("Jacket brand is: " + pumaWinterWearJacket.brand);
		System.out.println("Jacket color is: " + pumaWinterWearJacket.color);
		System.out.println("Jacket size is: " + pumaWinterWearJacket.size);
		System.out.println("Jacket price is: " + pumaWinterWearJacket.price);
		System.out.println("Waterproof: " + pumaWinterWearJacket.waterproof);

		Jacket wildcraftAdventureJacket = new Jacket("Wildcraft","Green","L",4100,true);
		System.out.println("Jacket brand is: " + wildcraftAdventureJacket.brand);
		System.out.println("Jacket color is: " + wildcraftAdventureJacket.color);
		System.out.println("Jacket size is: " + wildcraftAdventureJacket.size);
		System.out.println("Jacket price is: " + wildcraftAdventureJacket.price);
		System.out.println("Waterproof: " + wildcraftAdventureJacket.waterproof);

		Jacket hmFashionJacket = new Jacket("H&M","Pink","M",2500,false);
		System.out.println("Jacket brand is: " + hmFashionJacket.brand);
		System.out.println("Jacket color is: " + hmFashionJacket.color);
		System.out.println("Jacket size is: " + hmFashionJacket.size);
		System.out.println("Jacket price is: " + hmFashionJacket.price);
		System.out.println("Waterproof: " + hmFashionJacket.waterproof);

		Jacket roadsterDailyJacket = new Jacket("Roadster","Black","L",2100,false);
		System.out.println("Jacket brand is: " + roadsterDailyJacket.brand);
		System.out.println("Jacket color is: " + roadsterDailyJacket.color);
		System.out.println("Jacket size is: " + roadsterDailyJacket.size);
		System.out.println("Jacket price is: " + roadsterDailyJacket.price);
		System.out.println("Waterproof: " + roadsterDailyJacket.waterproof);

	}
}