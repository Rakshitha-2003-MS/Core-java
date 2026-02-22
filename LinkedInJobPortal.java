class LinkedInJobPortal{

	public static String[] searchJobsByCompany(String companyName){
		System.out.println("Invoked searchJobsByCompany...\n");
		
		if(companyName == "TCS"){
			String[] tcsJobs = {"Java Developer","Python Developer","Data Analyst","System Engineer","QA Engineer","DevOps Engineer","Cloud Engineer","UI Developer","Backend Developer","Frontend Developer","Business Analyst","Network Engineer","Support Engineer","SAP Consultant","Automation Tester","Full Stack Developer","AI Engineer","ML Engineer","Cyber Security Analyst","Database Administrator"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return tcsJobs;
		}
		else if(companyName == "Infosys"){
			String[] infosysJobs = {"Software Developer","Test Engineer","Data Engineer","Power BI Developer","Cloud Architect","React Developer","Angular Developer","Technical Support Engineer","HR Executive","Project Manager","Solution Architect","System Analyst","Oracle Developer","SAP Developer","Automation Engineer","Security Engineer","Mobile App Developer","DevOps Specialist","Python Analyst","AI Specialist"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return infosysJobs;
		}
		else if(companyName == "Wipro"){
			String[] wiproJobs = {"Java Engineer","DotNet Developer","Data Scientist","Cloud Engineer","System Administrator","QA Analyst","DevOps Engineer","Frontend Developer","Backend Developer","Full Stack Developer","Cyber Security Engineer","Network Analyst","Support Executive","Project Lead","Technical Architect","AI Developer","ML Engineer","Business Analyst","SAP Consultant","Automation Tester"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return wiproJobs;
		}
		else if(companyName == "HCL"){
			String[] hclJobs = {"Software Engineer","Python Developer","Java Developer","Cloud Consultant","System Engineer","Technical Support","DevOps Engineer","Data Analyst","AI Engineer","ML Developer","Full Stack Developer","React Developer","Angular Developer","Network Engineer","Security Analyst","Database Administrator","Project Manager","SAP Analyst","Automation Engineer","UI Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return hclJobs;
		}
		else if(companyName == "Accenture"){
			String[] accentureJobs = {"Application Developer","Cloud Engineer","Data Engineer","System Analyst","Business Analyst","Java Developer","Python Developer","DevOps Engineer","AI Specialist","ML Engineer","Cyber Security Analyst","Network Engineer","Project Manager","SAP Consultant","Oracle Developer","Automation Tester","Frontend Developer","Backend Developer","Full Stack Developer","Technical Architect"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return accentureJobs;
		}
		else if(companyName == "IBM"){
		String[] ibmJobs = {"Software Engineer","Java Developer","Cloud Engineer","Data Scientist","AI Engineer","ML Engineer","DevOps Engineer","System Analyst","Cyber Security Analyst","Backend Developer","Frontend Developer","Full Stack Developer","Support Engineer","Network Engineer","Database Administrator","Automation Tester","Business Analyst","SAP Consultant","Technical Architect","Project Manager"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return ibmJobs;
		}
		else if(companyName == "Capgemini"){
		String[] capgeminiJobs = {"Java Developer","Python Developer","Data Analyst","Cloud Architect","DevOps Engineer","QA Engineer","Frontend Developer","Backend Developer","Full Stack Developer","System Engineer","AI Developer","ML Engineer","Network Engineer","Security Analyst","Business Analyst","SAP Developer","Automation Engineer","Technical Lead","Support Executive","Project Manager"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return capgeminiJobs;
		}
		else if(companyName == "Cognizant"){
		String[] cognizantJobs = {"Software Developer","System Analyst","Java Engineer","Python Developer","Cloud Engineer","DevOps Engineer","Data Engineer","AI Specialist","ML Developer","Frontend Developer","Backend Developer","Full Stack Developer","Security Engineer","Network Analyst","Automation Tester","Business Analyst","Support Engineer","Technical Architect","Database Administrator","Project Lead"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return cognizantJobs;
		}
		else if(companyName == "TechMahindra"){
		String[] techmJobs = {"Java Developer","DotNet Developer","Cloud Engineer","System Engineer","Data Analyst","AI Engineer","ML Engineer","DevOps Specialist","QA Engineer","Frontend Developer","Backend Developer","Full Stack Developer","Network Engineer","Cyber Security Analyst","Automation Tester","SAP Consultant","Business Analyst","Support Executive","Technical Lead","Project Manager"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return techmJobs;
		}
		else if(companyName == "Oracle"){
		String[] oracleJobs = {"Oracle Developer","Database Administrator","Cloud Engineer","Java Developer","System Analyst","DevOps Engineer","Data Engineer","AI Developer","ML Engineer","Frontend Developer","Backend Developer","Full Stack Developer","Security Analyst","Network Engineer","Automation Tester","Business Analyst","Support Engineer","Technical Architect","Project Manager","SAP Analyst"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return oracleJobs;
		}
		else if(companyName == "Google"){
		String[] googleJobs = {"Software Engineer","Cloud Engineer","Data Scientist","AI Engineer","ML Engineer","Site Reliability Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Security Engineer","Product Manager","UX Designer","DevOps Engineer","System Engineer","Database Administrator","Automation Tester","Business Analyst","Technical Architect","Support Engineer","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return googleJobs;
		}
		else if(companyName == "Microsoft"){
		String[] microsoftJobs = {"Software Developer","Azure Engineer","Cloud Architect","Data Engineer","AI Specialist","ML Developer","DevOps Engineer","System Analyst","Backend Developer","Frontend Developer","Full Stack Developer","Cyber Security Engineer","Network Engineer","Automation Tester","Business Analyst","Support Executive","Database Administrator","Technical Lead","Project Manager","UI Developer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return microsoftJobs;
		}
		else if(companyName == "Amazon"){
		String[] amazonJobs = {"Software Engineer","Cloud Support Engineer","Data Analyst","AI Engineer","ML Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Security Analyst","Network Engineer","Database Administrator","Automation Tester","Business Analyst","System Engineer","Technical Architect","Support Engineer","Project Manager","UX Designer","Product Manager"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return amazonJobs;
		}
		else if(companyName == "Flipkart"){
		String[] flipkartJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Data Scientist","Cloud Engineer","DevOps Engineer","AI Engineer","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Engineer","Business Analyst","Product Manager","UI Developer","Database Administrator","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return flipkartJobs;
		}
		else if(companyName == "Zoho"){
		String[] zohoJobs = {"Software Developer","Java Developer","Python Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Cloud Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Engineer","Network Administrator","System Analyst","Technical Support","Business Analyst","UI Designer","Database Engineer","Project Lead","AI Developer","ML Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return zohoJobs;
		}
		else if(companyName == "Paytm"){
		String[] paytmJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Android Developer","iOS Developer","Cloud Engineer","DevOps Engineer","Data Analyst","Data Engineer","AI Engineer","ML Engineer","Cyber Security Analyst","QA Engineer","Automation Tester","Business Analyst","Product Manager","Support Engineer","Database Administrator","System Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return paytmJobs;
		}
		else if(companyName == "Byjus"){
		String[] byjusJobs = {"Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Cloud Engineer","DevOps Engineer","Data Analyst","Data Scientist","AI Specialist","ML Developer","QA Engineer","Automation Tester","Technical Support","Business Analyst","Content Developer","UI Designer","Security Analyst","Database Administrator","Project Manager","System Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return byjusJobs;
		}
		else if(companyName == "Swiggy"){
		String[] swiggyJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Android Developer","iOS Developer","Cloud Engineer","DevOps Engineer","Data Engineer","Data Analyst","AI Engineer","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Product Manager","Support Engineer","Network Engineer","System Administrator"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return swiggyJobs;
		}
		else if(companyName == "Zomato"){
		String[] zomatoJobs = {"Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Cloud Engineer","DevOps Engineer","Data Scientist","Data Analyst","AI Engineer","ML Engineer","QA Tester","Automation Engineer","Cyber Security Analyst","Business Analyst","Product Manager","Support Executive","Database Engineer","System Engineer","UI Developer","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return zomatoJobs;
		}
		else if(companyName == "PhonePe"){
		String[] phonepeJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Android Developer","iOS Developer","Cloud Engineer","DevOps Engineer","Data Analyst","Data Engineer","AI Engineer","ML Engineer","Security Analyst","QA Engineer","Automation Tester","Business Analyst","Product Manager","Support Engineer","Database Administrator","System Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return phonepeJobs;
		}
		else if(companyName == "Myntra"){
		String[] myntraJobs = {"Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Cloud Engineer","DevOps Engineer","Data Analyst","Data Scientist","AI Specialist","ML Developer","QA Engineer","Automation Tester","Security Engineer","Business Analyst","Product Manager","UI Designer","Database Administrator","Support Engineer","System Analyst","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return myntraJobs;
		}
		else if(companyName == "Deloitte"){
		String[] deloitteJobs = {"Consultant","Business Analyst","Data Analyst","Data Scientist","Cloud Consultant","Cyber Security Analyst","DevOps Engineer","Software Developer","Java Developer","Python Developer","QA Engineer","Automation Tester","SAP Consultant","Oracle Consultant","System Engineer","Technical Lead","Project Manager","Database Administrator","Support Engineer","AI Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return deloitteJobs;
		}
		else if(companyName == "EY"){
		String[] eyJobs = {"Consultant","Business Analyst","Data Analyst","Data Engineer","Cloud Engineer","Cyber Security Analyst","Software Developer","Java Engineer","Python Developer","QA Engineer","Automation Tester","DevOps Engineer","SAP Consultant","Oracle Developer","System Analyst","Project Manager","Technical Architect","Database Administrator","Support Executive","AI Specialist"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return eyJobs;
		}
		else if(companyName == "KPMG"){
		String[] kpmgJobs = {"Consultant","Business Analyst","Data Analyst","Data Scientist","Cloud Consultant","Cyber Security Analyst","Software Developer","Java Developer","Python Developer","QA Engineer","Automation Tester","DevOps Engineer","SAP Consultant","Oracle Developer","System Analyst","Project Manager","Technical Architect","Database Administrator","Support Engineer","AI Specialist"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return kpmgJobs;
		}
		else if(companyName == "PwC"){
		String[] pwcJobs = {"Consultant","Business Analyst","Data Engineer","Data Analyst","Cloud Engineer","Cyber Security Analyst","Software Developer","Java Engineer","Python Developer","QA Engineer","Automation Tester","DevOps Engineer","SAP Consultant","Oracle Consultant","System Engineer","Project Lead","Technical Architect","Database Administrator","Support Executive","AI Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return pwcJobs;
		}
		else if(companyName == "Intel"){
		String[] intelJobs = {"Software Engineer","Embedded Engineer","Hardware Engineer","Cloud Engineer","AI Engineer","ML Engineer","Data Analyst","System Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Database Administrator","Technical Lead","Project Manager","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return intelJobs;
		}
		else if(companyName == "Samsung"){
		String[] samsungJobs = {"Software Developer","Android Developer","Embedded Engineer","Cloud Engineer","AI Specialist","ML Developer","Data Analyst","DevOps Engineer","QA Engineer","Automation Engineer","Security Engineer","Network Administrator","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Technical Architect","Project Manager","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return samsungJobs;
		}
		else if(companyName == "Adobe"){
		String[] adobeJobs = {"Software Engineer","Frontend Developer","Backend Developer","Full Stack Developer","UI Designer","Cloud Engineer","AI Engineer","ML Engineer","Data Scientist","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","System Engineer","Database Administrator","Business Analyst","Product Manager","Technical Lead","Project Manager","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return adobeJobs;
		}
		else if(companyName == "Salesforce"){
		String[] salesforceJobs = {"Salesforce Developer","CRM Consultant","Cloud Engineer","Software Engineer","Java Developer","QA Engineer","Automation Tester","DevOps Engineer","Data Analyst","AI Engineer","ML Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Security Analyst","Business Analyst","System Administrator","Database Engineer","Project Manager","Support Executive"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return salesforceJobs;
		}
		else if(companyName == "SAP"){
		String[] sapJobs = {"SAP Consultant","SAP Developer","ABAP Developer","Cloud Engineer","Software Engineer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","AI Specialist","ML Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Lead","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return sapJobs;
		}
		else if(companyName == "TataElxsi"){
		String[] tataElxsiJobs = {"Software Engineer","Embedded Engineer","Automotive Engineer","Cloud Engineer","AI Engineer","ML Developer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return tataElxsiJobs;
		}
		else if(companyName == "Mindtree"){
		String[] mindtreeJobs = {"Software Developer","Java Engineer","Python Developer","Cloud Engineer","DevOps Engineer","Data Analyst","AI Engineer","ML Engineer","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return mindtreeJobs;
		}
		else if(companyName == "L&T"){
		String[] ltJobs = {"Software Engineer","Civil Engineer","Mechanical Engineer","Electrical Engineer","Cloud Engineer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","AI Engineer","ML Developer","System Engineer","Network Engineer","Security Analyst","Backend Developer","Frontend Developer","Full Stack Developer","Project Manager","Technical Lead","Support Executive"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return ltJobs;
		}		
		else if(companyName == "Infosys BPM"){
		String[] infosysBpmJobs = {"Process Executive","Business Analyst","Data Analyst","Cloud Engineer","Software Developer","QA Engineer","Automation Tester","DevOps Engineer","System Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Security Analyst","Network Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive","AI Engineer","ML Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return infosysBpmJobs;
		}
		else if(companyName == "TataPower"){
		String[] tataPowerJobs = {"Electrical Engineer","Mechanical Engineer","Civil Engineer","Software Engineer","Cloud Engineer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","AI Specialist","ML Engineer","System Engineer","Network Engineer","Security Analyst","Backend Developer","Frontend Developer","Full Stack Developer","Project Manager","Technical Lead","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return tataPowerJobs;
		}
		else if(companyName == "Bosch"){
		String[] boschJobs = {"Embedded Engineer","Software Developer","Automotive Engineer","Cloud Engineer","AI Engineer","ML Developer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","Security Engineer","Network Administrator","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Technical Architect","Project Manager","Support Executive"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return boschJobs;
		}
		else if(companyName == "Siemens"){
		String[] siemensJobs = {"Software Engineer","Electrical Engineer","Mechanical Engineer","Automation Engineer","Cloud Engineer","AI Specialist","ML Engineer","Data Analyst","DevOps Engineer","QA Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Security Analyst","System Engineer","Database Administrator","Project Manager","Technical Lead","Support Engineer","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return siemensJobs;
		}
		else if(companyName == "Walmart"){
		String[] walmartJobs = {"Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Cloud Engineer","Data Scientist","AI Engineer","ML Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Product Manager","System Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return walmartJobs;
		}
		else if(companyName == "HSBC"){
		String[] hsbcJobs = {"Banking Analyst","Data Analyst","Software Engineer","Cloud Engineer","DevOps Engineer","Cyber Security Analyst","AI Engineer","ML Developer","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return hsbcJobs;
		}
		else if(companyName == "GoldmanSachs"){
		String[] goldmanJobs = {"Financial Analyst","Data Scientist","Software Engineer","Cloud Engineer","DevOps Engineer","AI Specialist","ML Engineer","Cyber Security Analyst","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Architect","Project Manager","Support Engineer","Network Analyst"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return goldmanJobs;
		}
		else if(companyName == "JP Morgan"){
		String[] jpmorganJobs = {"Financial Analyst","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Engineer","ML Developer","Cyber Security Analyst","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return jpmorganJobs;
		}
		else if(companyName == "MorganStanley"){
		String[] morganJobs = {"Financial Analyst","Software Engineer","Data Scientist","Cloud Engineer","DevOps Engineer","AI Specialist","ML Engineer","Cyber Security Analyst","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Architect","Project Manager","Support Engineer","Network Analyst"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return morganJobs;
		}
		else if(companyName == "AxisBank"){
		String[] axisJobs = {"Banking Executive","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","Cyber Security Analyst","AI Engineer","ML Developer","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return axisJobs;
		}
		else if(companyName == "ICICIBank"){
		String[] iciciJobs = {"Banking Executive","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","Cyber Security Analyst","AI Engineer","ML Developer","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return iciciJobs;
		}
		else if(companyName == "HDFCBank"){
		String[] hdfcJobs = {"Relationship Manager","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","Cyber Security Analyst","AI Specialist","ML Engineer","QA Engineer","Automation Tester","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Engineer","Network Administrator"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return hdfcJobs;
		}
		else if(companyName == "Reliance"){
		String[] relianceJobs = {"Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Engineer","ML Developer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Product Manager"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return relianceJobs;
		}
		else if(companyName == "RelianceJio"){
		String[] jioJobs = {"Telecom Engineer","Software Developer","Cloud Engineer","DevOps Engineer","Data Analyst","AI Engineer","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Network Administrator","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Executive"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return jioJobs;
		}
		else if(companyName == "AirIndia"){
		String[] airindiaJobs = {"Aviation Engineer","Software Engineer","Cloud Engineer","Data Analyst","DevOps Engineer","AI Specialist","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Administrator","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Backend Developer","Frontend Developer","Full Stack Developer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return airindiaJobs;
		}
		else if(companyName == "IndiGo"){
		String[] indigoJobs = {"Aviation Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Engineer","ML Developer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Executive","Backend Developer","Frontend Developer","Full Stack Developer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return indigoJobs;
		}
		else if(companyName == "TataMotors"){
		String[] tataMotorsJobs = {"Automotive Engineer","Software Engineer","Embedded Engineer","Cloud Engineer","AI Engineer","ML Developer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Project Manager","Technical Lead","Support Executive"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return tataMotorsJobs;
		}
		else if(companyName == "Mahindra"){
		String[] mahindraJobs = {"Automotive Engineer","Software Developer","Embedded Engineer","Cloud Engineer","AI Specialist","ML Engineer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Project Manager","Technical Lead","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return mahindraJobs;
		}
		else if(companyName == "MarutiSuzuki"){
		String[] marutiJobs = {"Automobile Engineer","Software Engineer","Embedded Engineer","Cloud Engineer","AI Engineer","ML Developer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Project Manager","Technical Lead","Support Executive"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return marutiJobs;
		}
		else if(companyName == "HeroMotoCorp"){
		String[] heroJobs = {"Mechanical Engineer","Software Developer","Embedded Engineer","Cloud Engineer","AI Specialist","ML Engineer","Data Analyst","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","Backend Developer","Frontend Developer","Full Stack Developer","System Engineer","Database Administrator","Project Manager","Technical Lead","Support Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return heroJobs;
		}
		else if(companyName == "Nestle"){
		String[] nestleJobs = {"Food Technologist","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Engineer","ML Developer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Backend Developer","Frontend Developer","Full Stack Developer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return nestleJobs;
		}
		else if(companyName == "ITC"){
		String[] itcJobs = {"Business Analyst","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Specialist","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Engineer","Database Administrator","Project Manager","Technical Lead","Support Executive","Backend Developer","Frontend Developer","Full Stack Developer","Product Manager"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return itcJobs;
		}
		else if(companyName == "Britannia"){
		String[] britanniaJobs = {"Food Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Engineer","ML Developer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Backend Developer","Frontend Developer","Full Stack Developer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return britanniaJobs;
		}
		else if(companyName == "PepsiCo"){
		String[] pepsicoJobs = {"Supply Chain Analyst","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Specialist","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Backend Developer","Frontend Developer","Full Stack Developer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return pepsicoJobs;
		}
		else if(companyName == "CocaCola"){
		String[] cocaJobs = {"Supply Chain Executive","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Engineer","ML Developer","QA Engineer","Automation Tester","Security Analyst","Network Engineer","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Backend Developer","Frontend Developer","Full Stack Developer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return cocaJobs;
		}
		else if(companyName == "Uber"){
		String[] uberJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Cloud Engineer","Data Scientist","AI Engineer","ML Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Product Manager","Business Analyst","System Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return uberJobs;
		}
		else if(companyName == "Ola"){
		String[] olaJobs = {"Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Cloud Engineer","Data Analyst","AI Specialist","ML Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Product Manager","System Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return olaJobs;
		}
		else if(companyName == "RedBus"){
		String[] redbusJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Cloud Engineer","Data Analyst","AI Engineer","ML Developer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Product Manager","System Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return redbusJobs;
		}
		else if(companyName == "MakeMyTrip"){
		String[] mmtJobs = {"Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Cloud Engineer","Data Analyst","AI Specialist","ML Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Product Manager","System Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return mmtJobs;
		}
		else if(companyName == "Cleartrip"){
		String[] cleartripJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Cloud Engineer","Data Analyst","AI Engineer","ML Developer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Product Manager","System Engineer","Database Administrator","Technical Lead","Project Manager","Support Executive","Network Engineer"};
		System.out.println("\nEnd of searchJobsByCompany...");
		return cleartripJobs;
		}
		else if(companyName == "Bosch"){
			String[] boschJobs = {"Embedded Engineer","Mechanical Engineer","Software Developer","Cloud Engineer","Data Analyst","AI Engineer","ML Engineer","DevOps Engineer","QA Engineer","Automation Tester","Cyber Security Analyst","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Engineer","Network Engineer","IoT Engineer","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return boschJobs;
		}
		else if(companyName == "Siemens"){
			String[] siemensJobs = {"Electrical Engineer","Automation Engineer","Software Engineer","Cloud Engineer","Data Analyst","AI Specialist","ML Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Technical Lead","Project Manager","Support Executive","Network Engineer","Embedded Engineer","IoT Developer","Product Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return siemensJobs;
		}
		else if(companyName == "LarsenToubro"){
			String[] ltJobs = {"Civil Engineer","Mechanical Engineer","Electrical Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Engineer","Network Engineer","Embedded Engineer","Design Engineer","Site Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return ltJobs;
		}
		else if(companyName == "Adani"){
			String[] adaniJobs = {"Energy Engineer","Electrical Engineer","Data Analyst","Software Engineer","Cloud Engineer","DevOps Engineer","AI Engineer","ML Developer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Operations Manager","Supply Chain Analyst","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return adaniJobs;
		}
		else if(companyName == "Vedanta"){
			String[] vedantaJobs = {"Mining Engineer","Mechanical Engineer","Electrical Engineer","Data Analyst","Software Developer","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Engineer","Network Engineer","Operations Executive","Safety Officer","Process Engineer","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return vedantaJobs;
		}
		else if(companyName == "AsianPaints"){
			String[] asianPaintsJobs = {"Chemical Engineer","Production Engineer","Data Analyst","Software Engineer","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Supply Chain Analyst","Product Manager","Automation Engineer","Process Engineer","Quality Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return asianPaintsJobs;
		}
		else if(companyName == "Titan"){
			String[] titanJobs = {"Design Engineer","Mechanical Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Product Manager","UI Designer","Automation Tester","Operations Executive","Quality Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return titanJobs;
		}
		else if(companyName == "BajajFinserv"){
			String[] bajajJobs = {"Financial Analyst","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Specialist","ML Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Risk Analyst","Backend Developer","Frontend Developer","Full Stack Developer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return bajajJobs;
		}
		else if(companyName == "SunPharma"){
			String[] sunpharmaJobs = {"Pharmacologist","Chemical Engineer","Data Analyst","Software Developer","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Research Scientist","Automation Tester","Process Engineer","Quality Analyst","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return sunpharmaJobs;
		}
		else if(companyName == "DrReddys"){
			String[] drreddysJobs = {"Pharma Researcher","Chemical Engineer","Data Analyst","Software Engineer","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Automation Tester","Quality Engineer","Process Engineer","Product Manager","Operations Executive"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return drreddysJobs;
		}
		else if(companyName == "Havells"){
			String[] havellsJobs = {"Electrical Engineer","Production Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Automation Engineer","Process Engineer","Quality Analyst","Supply Chain Analyst","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return havellsJobs;
		}
		else if(companyName == "Voltas"){
			String[] voltasJobs = {"HVAC Engineer","Mechanical Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Engineer","Network Engineer","Automation Tester","Quality Engineer","Operations Executive","Product Manager","Service Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return voltasJobs;
		}
		else if(companyName == "Godrej"){
			String[] godrejJobs = {"Industrial Engineer","Mechanical Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Automation Engineer","Quality Analyst","Product Manager","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return godrejJobs;
		}
		else if(companyName == "Pidilite"){
			String[] pidiliteJobs = {"Chemical Engineer","Production Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Automation Tester","Quality Analyst","Supply Chain Executive","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return pidiliteJobs;
		}
		else if(companyName == "DLF"){
			String[] dlfJobs = {"Civil Engineer","Architect","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Site Engineer","Quality Engineer","Operations Manager","Product Manager","Facility Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return dlfJobs;
		}
		else if(companyName == "Sobha"){
			String[] sobhaJobs = {"Civil Engineer","Structural Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Site Engineer","Quality Analyst","Operations Executive","Product Manager","Design Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return sobhaJobs;
		}
		else if(companyName == "Biocon"){
			String[] bioconJobs = {"Biotech Researcher","Chemical Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Automation Tester","Quality Analyst","Product Manager","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return bioconJobs;
		}
		else if(companyName == "Mindtree"){
			String[] mindtreeJobs = {"Software Engineer","Full Stack Developer","Backend Developer","Frontend Developer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Engineer","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Technical Lead","Project Manager","Database Administrator","System Engineer","Support Executive","Network Engineer","Consultant"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return mindtreeJobs;
		}
		else if(companyName == "Mphasis"){
			String[] mphasisJobs = {"Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","AI Specialist","ML Engineer","QA Engineer","Automation Tester","Security Analyst","Business Analyst","Technical Lead","Project Manager","Database Administrator","System Engineer","Support Executive","Network Engineer","Consultant"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return mphasisJobs;
		}
		else if(companyName == "Zoho"){
			String[] zohoJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Cloud Engineer","Data Analyst","AI Engineer","ML Engineer","DevOps Engineer","QA Engineer","Automation Tester","Security Analyst","Product Manager","Business Analyst","Technical Lead","Project Manager","Database Administrator","System Engineer","Support Executive","Network Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return zohoJobs;
		}
		else if(companyName == "RockstarGames"){
			String[] rockstarJobs = {"Game Developer","Gameplay Programmer","AI Programmer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","Automation Tester","DevOps Engineer","Cloud Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Artist"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return rockstarJobs;
		}
		else if(companyName == "Ubisoft"){
			String[] ubisoftJobs = {"Game Developer","Engine Programmer","AI Engineer","Graphics Programmer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Cloud Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Engineer","Product Manager","Project Manager","Technical Director","UI Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return ubisoftJobs;
		}
		else if(companyName == "ElectronicArts"){
			String[] eaJobs = {"Game Developer","Gameplay Engineer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","Automation Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","UI Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return eaJobs;
		}
		else if(companyName == "Activision"){
			String[] activisionJobs = {"Game Programmer","AI Engineer","Graphics Developer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","Automation Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","UI Designer","Sound Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return activisionJobs;
		}
		else if(companyName == "EpicGames"){
			String[] epicJobs = {"Engine Developer","Gameplay Programmer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Cloud Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Engineer","Product Manager","Project Manager","Technical Artist","UI Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return epicJobs;
		}
		else if(companyName == "Valve"){
			String[] valveJobs = {"Game Developer","Engine Programmer","AI Engineer","Graphics Programmer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","UI Designer","Sound Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return valveJobs;
		}
		else if(companyName == "Nintendo"){
			String[] nintendoJobs = {"Game Developer","Gameplay Engineer","AI Programmer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Engineer","Product Manager","Project Manager","Technical Director","UI Designer","Hardware Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return nintendoJobs;
		}
		else if(companyName == "SonyInteractive"){
			String[] sonyJobs = {"Game Developer","Engine Programmer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Cloud Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Artist","UI Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return sonyJobs;
		}
		else if(companyName == "SquareEnix"){
			String[] squareJobs = {"Game Developer","AI Programmer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Engineer","Product Manager","Project Manager","Technical Lead","UI Designer","Sound Designer","Story Writer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return squareJobs;
		}
		else if(companyName == "BandaiNamco"){
			String[] bandaiJobs = {"Game Programmer","AI Engineer","Graphics Developer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","UI Designer","Sound Engineer","Localization Specialist"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return bandaiJobs;
		}
		else if(companyName == "CDProjekt"){
			String[] cdJobs = {"Game Developer","Engine Programmer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Director","UI Designer","Story Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return cdJobs;
		}
		else if(companyName == "RiotGames"){
			String[] riotJobs = {"Game Developer","Gameplay Engineer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Engineer","Product Manager","Project Manager","Technical Lead","UI Designer","Esports Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return riotJobs;
		}
		else if(companyName == "Blizzard"){
			String[] blizzardJobs = {"Game Developer","Engine Programmer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Artist","UI Designer","Sound Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return blizzardJobs;
		}
		else if(companyName == "Supercell"){
			String[] supercellJobs = {"Mobile Game Developer","Gameplay Engineer","AI Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Cloud Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","UI Designer","Data Analyst","Monetization Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return supercellJobs;
		}
		else if(companyName == "NaughtyDog"){
			String[] naughtyJobs = {"Game Developer","AI Programmer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Engineer","Product Manager","Project Manager","Technical Lead","UI Designer","Sound Engineer","Story Writer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return naughtyJobs;
		}
		else if(companyName == "Capcom"){
			String[] capcomJobs = {"Game Programmer","AI Engineer","Graphics Developer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","UI Designer","Sound Designer","Localization Specialist"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return capcomJobs;
		}
		else if(companyName == "Konami"){
			String[] konamiJobs = {"Game Developer","Engine Programmer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Analyst","Product Manager","Project Manager","Technical Director","UI Designer","Sound Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return konamiJobs;
		}
		else if(companyName == "Sega"){
			String[] segaJobs = {"Game Programmer","AI Engineer","Graphics Developer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Network Engineer","Security Engineer","Product Manager","Project Manager","Technical Lead","UI Designer","Sound Designer","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return segaJobs;
		}
		else if(companyName == "Gameloft"){
			String[] gameloftJobs = {"Mobile Game Developer","Gameplay Engineer","AI Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Tester","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Cloud Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","UI Designer","Data Analyst","Monetization Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return gameloftJobs;
		}
		else if(companyName == "TencentGames"){
			String[] tencentJobs = {"Game Developer","AI Engineer","Graphics Engineer","Game Designer","Level Designer","3D Artist","Animator","QA Engineer","DevOps Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Cloud Engineer","Security Engineer","Product Manager","Project Manager","Technical Director","UI Designer","Data Scientist","Network Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return tencentJobs;
		}
		else if(companyName == "ISRO"){
			String[] isroJobs = {"Aerospace Engineer","Satellite Engineer","Rocket Propulsion Engineer","Software Developer","Embedded Engineer","Data Scientist","AI Engineer","ML Engineer","Systems Engineer","Network Engineer","Cyber Security Analyst","Project Manager","Technical Lead","Research Scientist","Control Systems Engineer","Database Administrator","DevOps Engineer","Cloud Engineer","QA Engineer","Mission Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return isroJobs;
		}
		else if(companyName == "SpaceXIndia"){
			String[] spacexJobs = {"Aerospace Engineer","Rocket Engineer","Software Engineer","Embedded Systems Engineer","AI Engineer","ML Engineer","Data Analyst","Systems Engineer","Network Engineer","Security Engineer","Project Manager","Technical Lead","Research Scientist","QA Engineer","Automation Tester","Cloud Engineer","DevOps Engineer","Mission Planner","Control Systems Engineer","Avionics Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return spacexJobs;
		}
		else if(companyName == "ApolloHospitals"){
			String[] apolloJobs = {"Doctor","Nurse","Pharmacist","Medical Lab Technician","Radiologist","Hospital Administrator","Data Analyst","Software Developer","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Administrator","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Health Informatics Specialist"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return apolloJobs;
		}
		else if(companyName == "Fortis"){
			String[] fortisJobs = {"Doctor","Surgeon","Nurse","Pharmacist","Medical Researcher","Hospital Administrator","Data Analyst","Software Engineer","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Healthcare Consultant"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return fortisJobs;
		}
		else if(companyName == "Decathlon"){
			String[] decathlonJobs = {"Sports Manager","Retail Executive","Supply Chain Analyst","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Product Designer","Marketing Executive","Operations Manager","Inventory Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return decathlonJobs;
		}
		else if(companyName == "Nykaa"){
			String[] nykaaJobs = {"Beauty Consultant","Marketing Manager","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Business Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Supply Chain Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return nykaaJobs;
		}
		else if(companyName == "Lenskart"){
			String[] lenskartJobs = {"Optometrist","Retail Manager","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Business Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Operations Executive"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return lenskartJobs;
		}
		else if(companyName == "Delhivery"){
			String[] delhiveryJobs = {"Logistics Manager","Supply Chain Analyst","Warehouse Executive","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Product Manager","Project Manager","Technical Lead","Backend Developer","Frontend Developer","Full Stack Developer","Support Executive","Network Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return delhiveryJobs;
		}
		else if(companyName == "BlueDart"){
			String[] bluedartJobs = {"Logistics Executive","Supply Chain Manager","Operations Manager","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Warehouse Manager","Fleet Manager","Product Manager","Automation Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return bluedartJobs;
		}
		else if(companyName == "IRCTC"){
			String[] irctcJobs = {"Railway Operations Manager","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Ticketing Executive","Customer Support Manager","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return irctcJobs;
		}
		else if(companyName == "PVR"){
			String[] pvrJobs = {"Cinema Manager","Operations Executive","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Marketing Executive","Product Manager","UI Designer","Content Manager","Event Coordinator"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return pvrJobs;
		}
		else if(companyName == "ZeeEntertainment"){
			String[] zeeJobs = {"Content Producer","Video Editor","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Business Analyst","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Media Planner","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return zeeJobs;
		}
		else if(companyName == "ONGC"){
			String[] ongcJobs = {"Petroleum Engineer","Geologist","Mechanical Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Drilling Engineer","Process Engineer","Safety Officer","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return ongcJobs;
		}
		else if(companyName == "NTPC"){
			String[] ntpcJobs = {"Electrical Engineer","Power Plant Engineer","Mechanical Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Operations Manager","Safety Engineer","Automation Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return ntpcJobs;
		}
		else if(companyName == "TataPower"){
			String[] tatapowerJobs = {"Electrical Engineer","Energy Analyst","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Automation Engineer","Process Engineer","Operations Manager","Product Manager","Safety Officer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return tatapowerJobs;
		}
		else if(companyName == "BharatElectronics"){
			String[] belJobs = {"Electronics Engineer","Embedded Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Defense Systems Engineer","Automation Tester","Research Engineer","Product Manager","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return belJobs;
		}
		else if(companyName == "Amul"){
			String[] amulJobs = {"Dairy Technologist","Supply Chain Manager","Production Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Quality Analyst","Operations Executive","Product Manager","Marketing Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return amulJobs;
		}
		else if(companyName == "ITDC"){
			String[] itdcJobs = {"Tourism Manager","Hotel Administrator","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Operations Manager","Marketing Executive","Product Manager","Customer Support Manager","Event Planner"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return itdcJobs;
		}
		else if(companyName == "OberoiHotels"){
			String[] oberoiJobs = {"Hotel Manager","Chef","Front Office Executive","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Operations Manager","Marketing Manager","Product Manager","Customer Experience Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return oberoiJobs;
		}
		else if(companyName == "MakeInIndia"){
			String[] makeinindiaJobs = {"Policy Analyst","Industrial Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Operations Manager","Supply Chain Analyst","Research Analyst","Product Manager","Consultant"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return makeinindiaJobs;
		}
		else if(companyName == "PayU"){
			String[] payuJobs = {"Fintech Analyst","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Risk Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Compliance Officer","Business Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return payuJobs;
		}
		else if(companyName == "Razorpay"){
			String[] razorpayJobs = {"Fintech Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Scientist","Cloud Engineer","DevOps Engineer","QA Engineer","Security Engineer","Risk Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Compliance Analyst","Business Analyst","API Developer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return razorpayJobs;
		}
		else if(companyName == "Dream11"){
			String[] dream11Jobs = {"Sports Analyst","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Scientist","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Marketing Manager","Business Analyst","AI Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return dream11Jobs;
		}
		else if(companyName == "Meesho"){
			String[] meeshoJobs = {"Ecommerce Manager","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Supply Chain Manager","Business Analyst","Marketing Executive"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return meeshoJobs;
		}
		else if(companyName == "UrbanCompany"){
			String[] urbanJobs = {"Operations Manager","Service Manager","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Business Analyst","Marketing Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return urbanJobs;
		}
		else if(companyName == "Boat"){
			String[] boatJobs = {"Product Designer","Electronics Engineer","Software Developer","Embedded Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Supply Chain Manager","Marketing Manager","Operations Executive","Quality Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return boatJobs;
		}
		else if(companyName == "Noise"){
			String[] noiseJobs = {"Hardware Engineer","Embedded Systems Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Product Manager","Marketing Executive","Operations Manager","Quality Analyst","UI Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return noiseJobs;
		}
		else if(companyName == "Bata"){
			String[] bataJobs = {"Retail Manager","Store Manager","Supply Chain Analyst","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Product Designer","Marketing Manager","Operations Executive","Quality Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return bataJobs;
		}
		else if(companyName == "Himalaya"){
			String[] himalayaJobs = {"Herbal Researcher","Pharmacologist","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Product Manager","Marketing Executive","Operations Manager","Quality Analyst","Supply Chain Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return himalayaJobs;
		}
		else if(companyName == "Dabur"){
			String[] daburJobs = {"Ayurvedic Specialist","Production Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Product Manager","Marketing Manager","Operations Executive","Quality Engineer","Supply Chain Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return daburJobs;
		}
		else if(companyName == "JioCinema"){
			String[] jiocinemaJobs = {"Content Manager","Video Streaming Engineer","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Media Planner","UI Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return jiocinemaJobs;
		}
		else if(companyName == "Hotstar"){
			String[] hotstarJobs = {"Streaming Engineer","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Scientist","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Media Analyst","UI Designer","Content Strategist"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return hotstarJobs;
		}
		else if(companyName == "KPMG"){
			String[] kpmgJobs = {"Audit Analyst","Tax Consultant","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Risk Consultant","Compliance Officer","Product Manager","Financial Analyst","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return kpmgJobs;
		}
		else if(companyName == "Deloitte"){
			String[] deloitteJobs = {"Consultant","Audit Executive","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Risk Analyst","Compliance Consultant","Product Manager","Financial Analyst","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return deloitteJobs;
		}
		else if(companyName == "PwC"){
			String[] pwcJobs = {"Tax Consultant","Audit Manager","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Risk Consultant","Compliance Analyst","Product Manager","Financial Analyst","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return pwcJobs;
		}
		else if(companyName == "EY"){
			String[] eyJobs = {"Consultant","Audit Analyst","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Risk Consultant","Compliance Officer","Product Manager","Financial Analyst","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return eyJobs;
		}
		else if(companyName == "BHEL"){
			String[] bhelJobs = {"Mechanical Engineer","Electrical Engineer","Software Developer","Embedded Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Operations Manager","Quality Engineer","Automation Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return bhelJobs;
		}
		else if(companyName == "CoalIndia"){
			String[] coalJobs = {"Mining Engineer","Geologist","Mechanical Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Safety Officer","Operations Manager","Quality Analyst","Supply Chain Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return coalJobs;
		}
		else if(companyName == "GAIL"){
			String[] gailJobs = {"Gas Engineer","Pipeline Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Operations Manager","Safety Officer","Quality Engineer","Automation Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return gailJobs;
		}
		else if(companyName == "IndianOil"){
			String[] ioclJobs = {"Petroleum Engineer","Refinery Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Operations Manager","Safety Officer","Quality Analyst","Automation Engineer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return ioclJobs;
		}
		else if(companyName == "Vistara"){
			String[] vistaraJobs = {"Pilot","Cabin Crew","Aviation Engineer","Ground Staff","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Operations Manager","Safety Officer","Customer Experience Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return vistaraJobs;
		}
		else if(companyName == "SpiceJet"){
			String[] spicejetJobs = {"Pilot","Aircraft Maintenance Engineer","Cabin Crew","Ground Operations Executive","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Safety Officer","Operations Manager","Customer Support Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return spicejetJobs;
		}
		else if(companyName == "LIC"){
			String[] licJobs = {"Insurance Advisor","Actuarial Analyst","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Risk Analyst","Compliance Officer","Operations Manager","Product Manager","Financial Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return licJobs;
		}
		else if(companyName == "PolicyBazaar"){
			String[] policyJobs = {"Insurance Consultant","Sales Executive","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Risk Analyst","Business Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return policyJobs;
		}
		else if(companyName == "Vedantu"){
			String[] vedantuJobs = {"Online Tutor","Content Creator","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","AI Engineer","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return vedantuJobs;
		}
		else if(companyName == "Unacademy"){
			String[] unacademyJobs = {"Educator","Course Designer","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Scientist","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Marketing Manager","Business Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return unacademyJobs;
		}
		else if(companyName == "Airtel"){
			String[] airtelJobs = {"Telecom Engineer","Network Engineer","Software Developer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Operations Manager","AI Engineer","Business Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return airtelJobs;
		}
		else if(companyName == "VodafoneIdea"){
			String[] viJobs = {"Telecom Engineer","Network Administrator","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Operations Manager","Risk Analyst","Business Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return viJobs;
		}
		else if(companyName == "AshokLeyland"){
			String[] ashokJobs = {"Automobile Engineer","Mechanical Engineer","Embedded Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Production Manager","Quality Engineer","Operations Manager","Product Designer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return ashokJobs;
		}
		else if(companyName == "TVSMotor"){
			String[] tvsJobs = {"Automotive Engineer","Mechanical Engineer","Embedded Systems Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Production Engineer","Quality Analyst","Operations Manager","Product Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return tvsJobs;
		}
		else if(companyName == "JSWSteel"){
			String[] jswJobs = {"Metallurgical Engineer","Mechanical Engineer","Software Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Safety Officer","Operations Manager","Quality Engineer","Supply Chain Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return jswJobs;
		}
		else if(companyName == "TataSteel"){
			String[] tatasteelJobs = {"Metallurgical Engineer","Mechanical Engineer","Electrical Engineer","Software Engineer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","System Engineer","Database Administrator","Business Analyst","Project Manager","Technical Lead","Support Executive","Network Engineer","Process Engineer","Operations Manager","Quality Engineer","Safety Officer"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return tatasteelJobs;
		}
		else if(companyName == "Udaan"){
			String[] udaanJobs = {"B2B Sales Manager","Supply Chain Analyst","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Operations Manager","Business Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return udaanJobs;
		}
		else if(companyName == "BigBasket"){
			String[] bigbasketJobs = {"Supply Chain Manager","Inventory Analyst","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Operations Manager","Marketing Executive"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return bigbasketJobs;
		}
		else if(companyName == "Freshworks"){
			String[] freshworksJobs = {"Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Engineer","Network Engineer","UX Designer","AI Engineer","Business Analyst","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return freshworksJobs;
		}
		else if(companyName == "Tally"){
			String[] tallyJobs = {"Accounting Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Business Analyst","UX Designer","Operations Manager","Financial Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return tallyJobs;
		}
		else if(companyName == "Practo"){
			String[] practoJobs = {"Healthcare Consultant","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","AI Engineer","Operations Manager","Business Analyst"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return practoJobs;
		}
		else if(companyName == "Cars24"){
			String[] cars24Jobs = {"Automobile Inspector","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Operations Manager","Business Analyst","Marketing Executive"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return cars24Jobs;
		}
		else if(companyName == "Oyo"){
			String[] oyoJobs = {"Hotel Operations Manager","Software Developer","Backend Engineer","Frontend Engineer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Revenue Manager","Business Analyst","Marketing Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return oyoJobs;
		}
		else if(companyName == "Snapdeal"){
			String[] snapdealJobs = {"Ecommerce Executive","Software Engineer","Backend Developer","Frontend Developer","Full Stack Developer","Data Analyst","Cloud Engineer","DevOps Engineer","QA Engineer","Security Analyst","Product Manager","Project Manager","Technical Lead","Database Administrator","System Engineer","Support Executive","Network Engineer","Operations Manager","Business Analyst","Marketing Executive"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return snapdealJobs;
		}
		else if(companyName == "Apollo Hospitals"){
			String[] apolloJobs = {"General Physician","Cardiologist","Neurologist","Orthopedic Surgeon","Pediatrician","Nurse","Lab Technician","Radiologist","Pharmacist","Medical Officer","Physiotherapist","Hospital Administrator","Medical Coder","Medical Billing Executive","Front Office Executive","HR Executive","IT Support Engineer","Biomedical Engineer","Quality Analyst","Operations Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return apolloJobs;
		}
		else if(companyName == "HDFC Bank"){
			String[] hdfcJobs = {"Relationship Manager","Probationary Officer","Branch Manager","Credit Analyst","Loan Processing Officer","Investment Advisor","Customer Service Executive","Cashier","Risk Analyst","Compliance Officer","Financial Analyst","Wealth Manager","Treasury Executive","Audit Officer","HR Executive","IT Officer","Operations Executive","Sales Officer","Collection Officer","Business Development Manager"};
			System.out.println("\nEnd of searchJobsByCompany...");
			return hdfcJobs;
		}				
		else{
			System.out.println("\n...Company Not found here..." + companyName);
		}
		
		return null;
	}
	
	public static void getJobNames(String[] jobs){
		System.out.println("\nFetching Job Names....\n");
		
		for(String job : jobs){
			System.out.println(job);
		}
		
		System.out.println("\nJob list is here...");
	}
} 