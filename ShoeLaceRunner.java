class ShoeLaceRunner {

    public static void main(String[] args) {

        System.out.println("------ Default Constructor ShoeLaces ------\n");

        // Default constructor objects
        ShoeLace defaultShoeLace1 = new ShoeLace();
        defaultShoeLace1.brand="Nike"; defaultShoeLace1.color="White"; defaultShoeLace1.length=120;
        defaultShoeLace1.material="Cotton"; defaultShoeLace1.price=150; defaultShoeLace1.elastic=true;
        defaultShoeLace1.type="Flat"; defaultShoeLace1.size="M"; defaultShoeLace1.country="USA"; defaultShoeLace1.durable=true;
        System.out.println(defaultShoeLace1.brand+" | "+defaultShoeLace1.color+" | "+defaultShoeLace1.length+"cm | "+
            defaultShoeLace1.material+" | $"+defaultShoeLace1.price+" | Elastic="+defaultShoeLace1.elastic+
            " | Type="+defaultShoeLace1.type+" | Size="+defaultShoeLace1.size+" | "+defaultShoeLace1.country+" | Durable="+defaultShoeLace1.durable);

        ShoeLace defaultShoeLace2 = new ShoeLace();
        defaultShoeLace2.brand="Adidas"; defaultShoeLace2.color="Black"; defaultShoeLace2.length=130;
        defaultShoeLace2.material="Polyester"; defaultShoeLace2.price=120; defaultShoeLace2.elastic=false;
        defaultShoeLace2.type="Round"; defaultShoeLace2.size="L"; defaultShoeLace2.country="Germany"; defaultShoeLace2.durable=true;
        System.out.println(defaultShoeLace2.brand+" | "+defaultShoeLace2.color+" | "+defaultShoeLace2.length+"cm | "+
            defaultShoeLace2.material+" | $"+defaultShoeLace2.price+" | Elastic="+defaultShoeLace2.elastic+
            " | Type="+defaultShoeLace2.type+" | Size="+defaultShoeLace2.size+" | "+defaultShoeLace2.country+" | Durable="+defaultShoeLace2.durable);

        ShoeLace defaultShoeLace3 = new ShoeLace();
        defaultShoeLace3.brand="Puma"; defaultShoeLace3.color="Red"; defaultShoeLace3.length=125;
        defaultShoeLace3.material="Cotton"; defaultShoeLace3.price=140; defaultShoeLace3.elastic=true;
        defaultShoeLace3.type="Flat"; defaultShoeLace3.size="M"; defaultShoeLace3.country="India"; defaultShoeLace3.durable=false;
        System.out.println(defaultShoeLace3.brand+" | "+defaultShoeLace3.color+" | "+defaultShoeLace3.length+"cm | "+
            defaultShoeLace3.material+" | $"+defaultShoeLace3.price+" | Elastic="+defaultShoeLace3.elastic+
            " | Type="+defaultShoeLace3.type+" | Size="+defaultShoeLace3.size+" | "+defaultShoeLace3.country+" | Durable="+defaultShoeLace3.durable);

        // defaultShoeLace4
        ShoeLace defaultShoeLace4 = new ShoeLace();
        defaultShoeLace4.brand="Reebok"; defaultShoeLace4.color="Blue"; defaultShoeLace4.length=135;
        defaultShoeLace4.material="Nylon"; defaultShoeLace4.price=130; defaultShoeLace4.elastic=false;
        defaultShoeLace4.type="Round"; defaultShoeLace4.size="L"; defaultShoeLace4.country="UK"; defaultShoeLace4.durable=true;
        System.out.println(defaultShoeLace4.brand+" | "+defaultShoeLace4.color+" | "+defaultShoeLace4.length+"cm | "+
            defaultShoeLace4.material+" | $"+defaultShoeLace4.price+" | Elastic="+defaultShoeLace4.elastic+
            " | Type="+defaultShoeLace4.type+" | Size="+defaultShoeLace4.size+" | "+defaultShoeLace4.country+" | Durable="+defaultShoeLace4.durable);

        // defaultShoeLace5
        ShoeLace defaultShoeLace5 = new ShoeLace();
        defaultShoeLace5.brand="UnderArmour"; defaultShoeLace5.color="Green"; defaultShoeLace5.length=140;
        defaultShoeLace5.material="Polyester"; defaultShoeLace5.price=160; defaultShoeLace5.elastic=true;
        defaultShoeLace5.type="Flat"; defaultShoeLace5.size="XL"; defaultShoeLace5.country="USA"; defaultShoeLace5.durable=true;
        System.out.println(defaultShoeLace5.brand+" | "+defaultShoeLace5.color+" | "+defaultShoeLace5.length+"cm | "+
            defaultShoeLace5.material+" | $"+defaultShoeLace5.price+" | Elastic="+defaultShoeLace5.elastic+
            " | Type="+defaultShoeLace5.type+" | Size="+defaultShoeLace5.size+" | "+defaultShoeLace5.country+" | Durable="+defaultShoeLace5.durable);

        // defaultShoeLace6
        ShoeLace defaultShoeLace6 = new ShoeLace();
        defaultShoeLace6.brand="Fila"; defaultShoeLace6.color="Yellow"; defaultShoeLace6.length=120;
        defaultShoeLace6.material="Cotton"; defaultShoeLace6.price=125; defaultShoeLace6.elastic=false;
        defaultShoeLace6.type="Round"; defaultShoeLace6.size="M"; defaultShoeLace6.country="Italy"; defaultShoeLace6.durable=true;
        System.out.println(defaultShoeLace6.brand+" | "+defaultShoeLace6.color+" | "+defaultShoeLace6.length+"cm | "+
            defaultShoeLace6.material+" | $"+defaultShoeLace6.price+" | Elastic="+defaultShoeLace6.elastic+
            " | Type="+defaultShoeLace6.type+" | Size="+defaultShoeLace6.size+" | "+defaultShoeLace6.country+" | Durable="+defaultShoeLace6.durable);

        // defaultShoeLace7
        ShoeLace defaultShoeLace7 = new ShoeLace();
        defaultShoeLace7.brand="Converse"; defaultShoeLace7.color="Pink"; defaultShoeLace7.length=130;
        defaultShoeLace7.material="Nylon"; defaultShoeLace7.price=135; defaultShoeLace7.elastic=true;
        defaultShoeLace7.type="Flat"; defaultShoeLace7.size="L"; defaultShoeLace7.country="USA"; defaultShoeLace7.durable=false;
        System.out.println(defaultShoeLace7.brand+" | "+defaultShoeLace7.color+" | "+defaultShoeLace7.length+"cm | "+
            defaultShoeLace7.material+" | $"+defaultShoeLace7.price+" | Elastic="+defaultShoeLace7.elastic+
            " | Type="+defaultShoeLace7.type+" | Size="+defaultShoeLace7.size+" | "+defaultShoeLace7.country+" | Durable="+defaultShoeLace7.durable);

        // defaultShoeLace8
        ShoeLace defaultShoeLace8 = new ShoeLace();
        defaultShoeLace8.brand="NewBalance"; defaultShoeLace8.color="Orange"; defaultShoeLace8.length=125;
        defaultShoeLace8.material="Polyester"; defaultShoeLace8.price=145; defaultShoeLace8.elastic=false;
        defaultShoeLace8.type="Round"; defaultShoeLace8.size="M"; defaultShoeLace8.country="UK"; defaultShoeLace8.durable=true;
        System.out.println(defaultShoeLace8.brand+" | "+defaultShoeLace8.color+" | "+defaultShoeLace8.length+"cm | "+
            defaultShoeLace8.material+" | $"+defaultShoeLace8.price+" | Elastic="+defaultShoeLace8.elastic+
            " | Type="+defaultShoeLace8.type+" | Size="+defaultShoeLace8.size+" | "+defaultShoeLace8.country+" | Durable="+defaultShoeLace8.durable);

        // defaultShoeLace9
        ShoeLace defaultShoeLace9 = new ShoeLace();
        defaultShoeLace9.brand="Skechers"; defaultShoeLace9.color="Grey"; defaultShoeLace9.length=135;
        defaultShoeLace9.material="Cotton"; defaultShoeLace9.price=155; defaultShoeLace9.elastic=true;
        defaultShoeLace9.type="Flat"; defaultShoeLace9.size="L"; defaultShoeLace9.country="USA"; defaultShoeLace9.durable=true;
        System.out.println(defaultShoeLace9.brand+" | "+defaultShoeLace9.color+" | "+defaultShoeLace9.length+"cm | "+
            defaultShoeLace9.material+" | $"+defaultShoeLace9.price+" | Elastic="+defaultShoeLace9.elastic+
            " | Type="+defaultShoeLace9.type+" | Size="+defaultShoeLace9.size+" | "+defaultShoeLace9.country+" | Durable="+defaultShoeLace9.durable);

        // defaultShoeLace10
        ShoeLace defaultShoeLace10 = new ShoeLace();
        defaultShoeLace10.brand="Vans"; defaultShoeLace10.color="Brown"; defaultShoeLace10.length=140;
        defaultShoeLace10.material="Nylon"; defaultShoeLace10.price=165; defaultShoeLace10.elastic=false;
        defaultShoeLace10.type="Round"; defaultShoeLace10.size="XL"; defaultShoeLace10.country="USA"; defaultShoeLace10.durable=true;
		System.out.println(defaultShoeLace10.brand+" | "+defaultShoeLace10.color+" | "+defaultShoeLace10.length+"cm | "+
			defaultShoeLace10.material+" | $"+defaultShoeLace10.price+" | Elastic="+defaultShoeLace10.elastic+
			" | Type="+defaultShoeLace10.type+" | Size="+defaultShoeLace10.size+" | "+defaultShoeLace10.country+" | Durable="+defaultShoeLace10.durable);
					
					// defaultShoeLace11
		ShoeLace defaultShoeLace11 = new ShoeLace();
		defaultShoeLace11.brand="Reebok"; defaultShoeLace11.color="Purple"; defaultShoeLace11.length=125;
		defaultShoeLace11.material="Cotton"; defaultShoeLace11.price=140; defaultShoeLace11.elastic=true;
		defaultShoeLace11.type="Flat"; defaultShoeLace11.size="M"; defaultShoeLace11.country="USA"; defaultShoeLace11.durable=false;
		System.out.println(defaultShoeLace11.brand+" | "+defaultShoeLace11.color+" | "+defaultShoeLace11.length+"cm | "+
			defaultShoeLace11.material+" | $"+defaultShoeLace11.price+" | Elastic="+defaultShoeLace11.elastic+
			" | Type="+defaultShoeLace11.type+" | Size="+defaultShoeLace11.size+" | "+defaultShoeLace11.country+" | Durable="+defaultShoeLace11.durable);

		// defaultShoeLace12
		ShoeLace defaultShoeLace12 = new ShoeLace();
		defaultShoeLace12.brand="Fila"; defaultShoeLace12.color="Orange"; defaultShoeLace12.length=130;
		defaultShoeLace12.material="Nylon"; defaultShoeLace12.price=155; defaultShoeLace12.elastic=false;
		defaultShoeLace12.type="Round"; defaultShoeLace12.size="L"; defaultShoeLace12.country="Italy"; defaultShoeLace12.durable=true;
		System.out.println(defaultShoeLace12.brand+" | "+defaultShoeLace12.color+" | "+defaultShoeLace12.length+"cm | "+
			defaultShoeLace12.material+" | $"+defaultShoeLace12.price+" | Elastic="+defaultShoeLace12.elastic+
			" | Type="+defaultShoeLace12.type+" | Size="+defaultShoeLace12.size+" | "+defaultShoeLace12.country+" | Durable="+defaultShoeLace12.durable);

		// defaultShoeLace13
		ShoeLace defaultShoeLace13 = new ShoeLace();
		defaultShoeLace13.brand="Converse"; defaultShoeLace13.color="Grey"; defaultShoeLace13.length=135;
		defaultShoeLace13.material="Polyester"; defaultShoeLace13.price=150; defaultShoeLace13.elastic=true;
		defaultShoeLace13.type="Flat"; defaultShoeLace13.size="M"; defaultShoeLace13.country="USA"; defaultShoeLace13.durable=false;
		System.out.println(defaultShoeLace13.brand+" | "+defaultShoeLace13.color+" | "+defaultShoeLace13.length+"cm | "+
			defaultShoeLace13.material+" | $"+defaultShoeLace13.price+" | Elastic="+defaultShoeLace13.elastic+
			" | Type="+defaultShoeLace13.type+" | Size="+defaultShoeLace13.size+" | "+defaultShoeLace13.country+" | Durable="+defaultShoeLace13.durable);

		// defaultShoeLace14
		ShoeLace defaultShoeLace14 = new ShoeLace();
		defaultShoeLace14.brand="NewBalance"; defaultShoeLace14.color="Brown"; defaultShoeLace14.length=140;
		defaultShoeLace14.material="Nylon"; defaultShoeLace14.price=160; defaultShoeLace14.elastic=false;
		defaultShoeLace14.type="Round"; defaultShoeLace14.size="L"; defaultShoeLace14.country="UK"; defaultShoeLace14.durable=true;
		System.out.println(defaultShoeLace14.brand+" | "+defaultShoeLace14.color+" | "+defaultShoeLace14.length+"cm | "+
			defaultShoeLace14.material+" | $"+defaultShoeLace14.price+" | Elastic="+defaultShoeLace14.elastic+
			" | Type="+defaultShoeLace14.type+" | Size="+defaultShoeLace14.size+" | "+defaultShoeLace14.country+" | Durable="+defaultShoeLace14.durable);

		// defaultShoeLace15
		ShoeLace defaultShoeLace15 = new ShoeLace();
		defaultShoeLace15.brand="Skechers"; defaultShoeLace15.color="Blue"; defaultShoeLace15.length=125;
		defaultShoeLace15.material="Cotton"; defaultShoeLace15.price=145; defaultShoeLace15.elastic=true;
		defaultShoeLace15.type="Flat"; defaultShoeLace15.size="M"; defaultShoeLace15.country="USA"; defaultShoeLace15.durable=true;
		System.out.println(defaultShoeLace15.brand+" | "+defaultShoeLace15.color+" | "+defaultShoeLace15.length+"cm | "+
			defaultShoeLace15.material+" | $"+defaultShoeLace15.price+" | Elastic="+defaultShoeLace15.elastic+
			" | Type="+defaultShoeLace15.type+" | Size="+defaultShoeLace15.size+" | "+defaultShoeLace15.country+" | Durable="+defaultShoeLace15.durable);

		// defaultShoeLace16
		ShoeLace defaultShoeLace16 = new ShoeLace();
		defaultShoeLace16.brand="Vans"; defaultShoeLace16.color="Black"; defaultShoeLace16.length=130;
		defaultShoeLace16.material="Polyester"; defaultShoeLace16.price=135; defaultShoeLace16.elastic=false;
		defaultShoeLace16.type="Round"; defaultShoeLace16.size="L"; defaultShoeLace16.country="USA"; defaultShoeLace16.durable=false;
		System.out.println(defaultShoeLace16.brand+" | "+defaultShoeLace16.color+" | "+defaultShoeLace16.length+"cm | "+
			defaultShoeLace16.material+" | $"+defaultShoeLace16.price+" | Elastic="+defaultShoeLace16.elastic+
			" | Type="+defaultShoeLace16.type+" | Size="+defaultShoeLace16.size+" | "+defaultShoeLace16.country+" | Durable="+defaultShoeLace16.durable);

		// defaultShoeLace17
		ShoeLace defaultShoeLace17 = new ShoeLace();
		defaultShoeLace17.brand="UnderArmour"; defaultShoeLace17.color="White"; defaultShoeLace17.length=125;
		defaultShoeLace17.material="Nylon"; defaultShoeLace17.price=150; defaultShoeLace17.elastic=true;
		defaultShoeLace17.type="Flat"; defaultShoeLace17.size="M"; defaultShoeLace17.country="USA"; defaultShoeLace17.durable=true;
		System.out.println(defaultShoeLace17.brand+" | "+defaultShoeLace17.color+" | "+defaultShoeLace17.length+"cm | "+
			defaultShoeLace17.material+" | $"+defaultShoeLace17.price+" | Elastic="+defaultShoeLace17.elastic+
			" | Type="+defaultShoeLace17.type+" | Size="+defaultShoeLace17.size+" | "+defaultShoeLace17.country+" | Durable="+defaultShoeLace17.durable);

		// defaultShoeLace18
		ShoeLace defaultShoeLace18 = new ShoeLace();
		defaultShoeLace18.brand="Fila"; defaultShoeLace18.color="Green"; defaultShoeLace18.length=130;
		defaultShoeLace18.material="Cotton"; defaultShoeLace18.price=155; defaultShoeLace18.elastic=false;
		defaultShoeLace18.type="Round"; defaultShoeLace18.size="L"; defaultShoeLace18.country="Italy"; defaultShoeLace18.durable=true;
		System.out.println(defaultShoeLace18.brand+" | "+defaultShoeLace18.color+" | "+defaultShoeLace18.length+"cm | "+
			defaultShoeLace18.material+" | $"+defaultShoeLace18.price+" | Elastic="+defaultShoeLace18.elastic+
			" | Type="+defaultShoeLace18.type+" | Size="+defaultShoeLace18.size+" | "+defaultShoeLace18.country+" | Durable="+defaultShoeLace18.durable);

		// defaultShoeLace19
		ShoeLace defaultShoeLace19 = new ShoeLace();
		defaultShoeLace19.brand="Converse"; defaultShoeLace19.color="Red"; defaultShoeLace19.length=135;
		defaultShoeLace19.material="Polyester"; defaultShoeLace19.price=160; defaultShoeLace19.elastic=true;
		defaultShoeLace19.type="Flat"; defaultShoeLace19.size="M"; defaultShoeLace19.country="USA"; defaultShoeLace19.durable=false;
		System.out.println(defaultShoeLace19.brand+" | "+defaultShoeLace19.color+" | "+defaultShoeLace19.length+"cm | "+
			defaultShoeLace19.material+" | $"+defaultShoeLace19.price+" | Elastic="+defaultShoeLace19.elastic+
			" | Type="+defaultShoeLace19.type+" | Size="+defaultShoeLace19.size+" | "+defaultShoeLace19.country+" | Durable="+defaultShoeLace19.durable);

		// defaultShoeLace20
		ShoeLace defaultShoeLace20 = new ShoeLace();
		defaultShoeLace20.brand="NewBalance"; defaultShoeLace20.color="Blue"; defaultShoeLace20.length=140;
		defaultShoeLace20.material="Nylon"; defaultShoeLace20.price=165; defaultShoeLace20.elastic=false;
		defaultShoeLace20.type="Round"; defaultShoeLace20.size="L"; defaultShoeLace20.country="UK"; defaultShoeLace20.durable=true;
		System.out.println(defaultShoeLace20.brand+" | "+defaultShoeLace20.color+" | "+defaultShoeLace20.length+"cm | "+
			defaultShoeLace20.material+" | $"+defaultShoeLace20.price+" | Elastic="+defaultShoeLace20.elastic+
			" | Type="+defaultShoeLace20.type+" | Size="+defaultShoeLace20.size+" | "+defaultShoeLace20.country+" | Durable="+defaultShoeLace20.durable);

		// defaultShoeLace21
		ShoeLace defaultShoeLace21 = new ShoeLace();
		defaultShoeLace21.brand="Skechers"; defaultShoeLace21.color="Grey"; defaultShoeLace21.length=125;
		defaultShoeLace21.material="Cotton"; defaultShoeLace21.price=140; defaultShoeLace21.elastic=true;
		defaultShoeLace21.type="Flat"; defaultShoeLace21.size="M"; defaultShoeLace21.country="USA"; defaultShoeLace21.durable=true;
		System.out.println(defaultShoeLace21.brand+" | "+defaultShoeLace21.color+" | "+defaultShoeLace21.length+"cm | "+
			defaultShoeLace21.material+" | $"+defaultShoeLace21.price+" | Elastic="+defaultShoeLace21.elastic+
			" | Type="+defaultShoeLace21.type+" | Size="+defaultShoeLace21.size+" | "+defaultShoeLace21.country+" | Durable="+defaultShoeLace21.durable);

		// defaultShoeLace22
		ShoeLace defaultShoeLace22 = new ShoeLace();
		defaultShoeLace22.brand="Vans"; defaultShoeLace22.color="Black"; defaultShoeLace22.length=130;
		defaultShoeLace22.material="Polyester"; defaultShoeLace22.price=135; defaultShoeLace22.elastic=false;
		defaultShoeLace22.type="Round"; defaultShoeLace22.size="L"; defaultShoeLace22.country="USA"; defaultShoeLace22.durable=false;
		System.out.println(defaultShoeLace22.brand+" | "+defaultShoeLace22.color+" | "+defaultShoeLace22.length+"cm | "+
			defaultShoeLace22.material+" | $"+defaultShoeLace22.price+" | Elastic="+defaultShoeLace22.elastic+
			" | Type="+defaultShoeLace22.type+" | Size="+defaultShoeLace22.size+" | "+defaultShoeLace22.country+" | Durable="+defaultShoeLace22.durable);

		// defaultShoeLace23
		ShoeLace defaultShoeLace23 = new ShoeLace();
		defaultShoeLace23.brand="UnderArmour"; defaultShoeLace23.color="White"; defaultShoeLace23.length=125;
		defaultShoeLace23.material="Nylon"; defaultShoeLace23.price=150; defaultShoeLace23.elastic=true;
		defaultShoeLace23.type="Flat"; defaultShoeLace23.size="M"; defaultShoeLace23.country="USA"; defaultShoeLace23.durable=true;
		System.out.println(defaultShoeLace23.brand+" | "+defaultShoeLace23.color+" | "+defaultShoeLace23.length+"cm | "+
			defaultShoeLace23.material+" | $"+defaultShoeLace23.price+" | Elastic="+defaultShoeLace23.elastic+
			" | Type="+defaultShoeLace23.type+" | Size="+defaultShoeLace23.size+" | "+defaultShoeLace23.country+" | Durable="+defaultShoeLace23.durable);

		// defaultShoeLace24
		ShoeLace defaultShoeLace24 = new ShoeLace();
		defaultShoeLace24.brand="Fila"; defaultShoeLace24.color="Green"; defaultShoeLace24.length=130;
		defaultShoeLace24.material="Cotton"; defaultShoeLace24.price=155; defaultShoeLace24.elastic=false;
		defaultShoeLace24.type="Round"; defaultShoeLace24.size="L"; defaultShoeLace24.country="Italy"; defaultShoeLace24.durable=true;
		System.out.println(defaultShoeLace24.brand+" | "+defaultShoeLace24.color+" | "+defaultShoeLace24.length+"cm | "+
			defaultShoeLace24.material+" | $"+defaultShoeLace24.price+" | Elastic="+defaultShoeLace24.elastic+
			" | Type="+defaultShoeLace24.type+" | Size="+defaultShoeLace24.size+" | "+defaultShoeLace24.country+" | Durable="+defaultShoeLace24.durable);

		// defaultShoeLace25
		ShoeLace defaultShoeLace25 = new ShoeLace();
		defaultShoeLace25.brand="Converse"; defaultShoeLace25.color="Red"; defaultShoeLace25.length=135;
		defaultShoeLace25.material="Polyester"; defaultShoeLace25.price=160; defaultShoeLace25.elastic=true;
		defaultShoeLace25.type="Flat"; defaultShoeLace25.size="M"; defaultShoeLace25.country="USA"; defaultShoeLace25.durable=false;
		System.out.println(defaultShoeLace25.brand+" | "+defaultShoeLace25.color+" | "+defaultShoeLace25.length+"cm | "+
			defaultShoeLace25.material+" | $"+defaultShoeLace25.price+" | Elastic="+defaultShoeLace25.elastic+
			" | Type="+defaultShoeLace25.type+" | Size="+defaultShoeLace25.size+" | "+defaultShoeLace25.country+" | Durable="+defaultShoeLace25.durable);


       System.out.println("\n------ Parameterized Constructor ShoeLace ------\n");

		// paramShoeLace1
		ShoeLace paramShoeLace1 = new ShoeLace("Nike","Black",120,"Cotton",150,true,"Flat","M","USA",true);
		System.out.println(paramShoeLace1.brand+" | "+paramShoeLace1.color+" | "+paramShoeLace1.length+"cm | "+
			paramShoeLace1.material+" | $"+paramShoeLace1.price+" | Elastic="+paramShoeLace1.elastic+
			" | Type="+paramShoeLace1.type+" | Size="+paramShoeLace1.size+" | "+paramShoeLace1.country+" | Durable="+paramShoeLace1.durable);

		// paramShoeLace2
		ShoeLace paramShoeLace2 = new ShoeLace("Adidas","White",125,"Polyester",160,false,"Round","L","Germany",true);
		System.out.println(paramShoeLace2.brand+" | "+paramShoeLace2.color+" | "+paramShoeLace2.length+"cm | "+
			paramShoeLace2.material+" | $"+paramShoeLace2.price+" | Elastic="+paramShoeLace2.elastic+
			" | Type="+paramShoeLace2.type+" | Size="+paramShoeLace2.size+" | "+paramShoeLace2.country+" | Durable="+paramShoeLace2.durable);

		// paramShoeLace3
		ShoeLace paramShoeLace3 = new ShoeLace("Puma","Red",130,"Nylon",140,true,"Flat","M","USA",false);
		System.out.println(paramShoeLace3.brand+" | "+paramShoeLace3.color+" | "+paramShoeLace3.length+"cm | "+
			paramShoeLace3.material+" | $"+paramShoeLace3.price+" | Elastic="+paramShoeLace3.elastic+
			" | Type="+paramShoeLace3.type+" | Size="+paramShoeLace3.size+" | "+paramShoeLace3.country+" | Durable="+paramShoeLace3.durable);

		// paramShoeLace4
		ShoeLace paramShoeLace4 = new ShoeLace("Reebok","Blue",135,"Cotton",155,false,"Round","L","UK",true);
		System.out.println(paramShoeLace4.brand+" | "+paramShoeLace4.color+" | "+paramShoeLace4.length+"cm | "+
			paramShoeLace4.material+" | $"+paramShoeLace4.price+" | Elastic="+paramShoeLace4.elastic+
			" | Type="+paramShoeLace4.type+" | Size="+paramShoeLace4.size+" | "+paramShoeLace4.country+" | Durable="+paramShoeLace4.durable);

		// paramShoeLace5
		ShoeLace paramShoeLace5 = new ShoeLace("Converse","Grey",140,"Polyester",165,true,"Flat","M","USA",true);
		System.out.println(paramShoeLace5.brand+" | "+paramShoeLace5.color+" | "+paramShoeLace5.length+"cm | "+
			paramShoeLace5.material+" | $"+paramShoeLace5.price+" | Elastic="+paramShoeLace5.elastic+
			" | Type="+paramShoeLace5.type+" | Size="+paramShoeLace5.size+" | "+paramShoeLace5.country+" | Durable="+paramShoeLace5.durable);

		// paramShoeLace6
		ShoeLace paramShoeLace6 = new ShoeLace("Vans","Brown",125,"Cotton",145,false,"Round","L","USA",false);
		System.out.println(paramShoeLace6.brand+" | "+paramShoeLace6.color+" | "+paramShoeLace6.length+"cm | "+
			paramShoeLace6.material+" | $"+paramShoeLace6.price+" | Elastic="+paramShoeLace6.elastic+
			" | Type="+paramShoeLace6.type+" | Size="+paramShoeLace6.size+" | "+paramShoeLace6.country+" | Durable="+paramShoeLace6.durable);

		// paramShoeLace7
		ShoeLace paramShoeLace7 = new ShoeLace("UnderArmour","Green",130,"Nylon",160,true,"Flat","M","USA",true);
		System.out.println(paramShoeLace7.brand+" | "+paramShoeLace7.color+" | "+paramShoeLace7.length+"cm | "+
			paramShoeLace7.material+" | $"+paramShoeLace7.price+" | Elastic="+paramShoeLace7.elastic+
			" | Type="+paramShoeLace7.type+" | Size="+paramShoeLace7.size+" | "+paramShoeLace7.country+" | Durable="+paramShoeLace7.durable);

		// paramShoeLace8
		ShoeLace paramShoeLace8 = new ShoeLace("Fila","Yellow",125,"Cotton",150,false,"Round","L","Italy",true);
		System.out.println(paramShoeLace8.brand+" | "+paramShoeLace8.color+" | "+paramShoeLace8.length+"cm | "+
			paramShoeLace8.material+" | $"+paramShoeLace8.price+" | Elastic="+paramShoeLace8.elastic+
			" | Type="+paramShoeLace8.type+" | Size="+paramShoeLace8.size+" | "+paramShoeLace8.country+" | Durable="+paramShoeLace8.durable);

		// paramShoeLace9
		ShoeLace paramShoeLace9 = new ShoeLace("NewBalance","Purple",135,"Polyester",165,true,"Flat","M","UK",false);
		System.out.println(paramShoeLace9.brand+" | "+paramShoeLace9.color+" | "+paramShoeLace9.length+"cm | "+
			paramShoeLace9.material+" | $"+paramShoeLace9.price+" | Elastic="+paramShoeLace9.elastic+
			" | Type="+paramShoeLace9.type+" | Size="+paramShoeLace9.size+" | "+paramShoeLace9.country+" | Durable="+paramShoeLace9.durable);

		// paramShoeLace10
		ShoeLace paramShoeLace10 = new ShoeLace("Skechers","Pink",140,"Nylon",155,false,"Round","L","USA",true);
		System.out.println(paramShoeLace10.brand+" | "+paramShoeLace10.color+" | "+paramShoeLace10.length+"cm | "+
			paramShoeLace10.material+" | $"+paramShoeLace10.price+" | Elastic="+paramShoeLace10.elastic+
			" | Type="+paramShoeLace10.type+" | Size="+paramShoeLace10.size+" | "+paramShoeLace10.country+" | Durable="+paramShoeLace10.durable);
			
			// paramShoeLace11
		ShoeLace paramShoeLace11 = new ShoeLace("Vans","Orange",125,"Cotton",140,true,"Flat","M","USA",false);
		System.out.println(paramShoeLace11.brand+" | "+paramShoeLace11.color+" | "+paramShoeLace11.length+"cm | "+
			paramShoeLace11.material+" | $"+paramShoeLace11.price+" | Elastic="+paramShoeLace11.elastic+
			" | Type="+paramShoeLace11.type+" | Size="+paramShoeLace11.size+" | "+paramShoeLace11.country+" | Durable="+paramShoeLace11.durable);

		// paramShoeLace12
		ShoeLace paramShoeLace12 = new ShoeLace("Converse","Grey",130,"Polyester",150,false,"Round","L","USA",true);
		System.out.println(paramShoeLace12.brand+" | "+paramShoeLace12.color+" | "+paramShoeLace12.length+"cm | "+
			paramShoeLace12.material+" | $"+paramShoeLace12.price+" | Elastic="+paramShoeLace12.elastic+
			" | Type="+paramShoeLace12.type+" | Size="+paramShoeLace12.size+" | "+paramShoeLace12.country+" | Durable="+paramShoeLace12.durable);

		// paramShoeLace13
		ShoeLace paramShoeLace13 = new ShoeLace("UnderArmour","White",135,"Nylon",160,true,"Flat","M","USA",true);
		System.out.println(paramShoeLace13.brand+" | "+paramShoeLace13.color+" | "+paramShoeLace13.length+"cm | "+
			paramShoeLace13.material+" | $"+paramShoeLace13.price+" | Elastic="+paramShoeLace13.elastic+
			" | Type="+paramShoeLace13.type+" | Size="+paramShoeLace13.size+" | "+paramShoeLace13.country+" | Durable="+paramShoeLace13.durable);

		// paramShoeLace14
		ShoeLace paramShoeLace14 = new ShoeLace("Fila","Green",140,"Cotton",155,false,"Round","L","Italy",true);
		System.out.println(paramShoeLace14.brand+" | "+paramShoeLace14.color+" | "+paramShoeLace14.length+"cm | "+
			paramShoeLace14.material+" | $"+paramShoeLace14.price+" | Elastic="+paramShoeLace14.elastic+
			" | Type="+paramShoeLace14.type+" | Size="+paramShoeLace14.size+" | "+paramShoeLace14.country+" | Durable="+paramShoeLace14.durable);

		// paramShoeLace15
		ShoeLace paramShoeLace15 = new ShoeLace("NewBalance","Blue",125,"Nylon",165,true,"Flat","M","UK",false);
		System.out.println(paramShoeLace15.brand+" | "+paramShoeLace15.color+" | "+paramShoeLace15.length+"cm | "+
			paramShoeLace15.material+" | $"+paramShoeLace15.price+" | Elastic="+paramShoeLace15.elastic+
			" | Type="+paramShoeLace15.type+" | Size="+paramShoeLace15.size+" | "+paramShoeLace15.country+" | Durable="+paramShoeLace15.durable);

		// paramShoeLace16
		ShoeLace paramShoeLace16 = new ShoeLace("Skechers","Pink",130,"Cotton",150,false,"Round","L","USA",true);
		System.out.println(paramShoeLace16.brand+" | "+paramShoeLace16.color+" | "+paramShoeLace16.length+"cm | "+
			paramShoeLace16.material+" | $"+paramShoeLace16.price+" | Elastic="+paramShoeLace16.elastic+
			" | Type="+paramShoeLace16.type+" | Size="+paramShoeLace16.size+" | "+paramShoeLace16.country+" | Durable="+paramShoeLace16.durable);

		// paramShoeLace17
		ShoeLace paramShoeLace17 = new ShoeLace("Vans","Black",135,"Polyester",140,true,"Flat","M","USA",false);
		System.out.println(paramShoeLace17.brand+" | "+paramShoeLace17.color+" | "+paramShoeLace17.length+"cm | "+
			paramShoeLace17.material+" | $"+paramShoeLace17.price+" | Elastic="+paramShoeLace17.elastic+
			" | Type="+paramShoeLace17.type+" | Size="+paramShoeLace17.size+" | "+paramShoeLace17.country+" | Durable="+paramShoeLace17.durable);

		// paramShoeLace18
		ShoeLace paramShoeLace18 = new ShoeLace("Reebok","Red",140,"Nylon",155,false,"Round","L","USA",true);
		System.out.println(paramShoeLace18.brand+" | "+paramShoeLace18.color+" | "+paramShoeLace18.length+"cm | "+
			paramShoeLace18.material+" | $"+paramShoeLace18.price+" | Elastic="+paramShoeLace18.elastic+
			" | Type="+paramShoeLace18.type+" | Size="+paramShoeLace18.size+" | "+paramShoeLace18.country+" | Durable="+paramShoeLace18.durable);

		// paramShoeLace19
		ShoeLace paramShoeLace19 = new ShoeLace("Converse","Grey",125,"Cotton",160,true,"Flat","M","USA",false);
		System.out.println(paramShoeLace19.brand+" | "+paramShoeLace19.color+" | "+paramShoeLace19.length+"cm | "+
			paramShoeLace19.material+" | $"+paramShoeLace19.price+" | Elastic="+paramShoeLace19.elastic+
			" | Type="+paramShoeLace19.type+" | Size="+paramShoeLace19.size+" | "+paramShoeLace19.country+" | Durable="+paramShoeLace19.durable);

		// paramShoeLace20
		ShoeLace paramShoeLace20 = new ShoeLace("NewBalance","Purple",130,"Polyester",165,false,"Round","L","UK",true);
		System.out.println(paramShoeLace20.brand+" | "+paramShoeLace20.color+" | "+paramShoeLace20.length+"cm | "+
			paramShoeLace20.material+" | $"+paramShoeLace20.price+" | Elastic="+paramShoeLace20.elastic+
			" | Type="+paramShoeLace20.type+" | Size="+paramShoeLace20.size+" | "+paramShoeLace20.country+" | Durable="+paramShoeLace20.durable);

		// paramShoeLace21
		ShoeLace paramShoeLace21 = new ShoeLace("Skechers","Orange",135,"Cotton",150,true,"Flat","M","USA",true);
		System.out.println(paramShoeLace21.brand+" | "+paramShoeLace21.color+" | "+paramShoeLace21.length+"cm | "+
			paramShoeLace21.material+" | $"+paramShoeLace21.price+" | Elastic="+paramShoeLace21.elastic+
			" | Type="+paramShoeLace21.type+" | Size="+paramShoeLace21.size+" | "+paramShoeLace21.country+" | Durable="+paramShoeLace21.durable);

		// paramShoeLace22
		ShoeLace paramShoeLace22 = new ShoeLace("Vans","Blue",140,"Polyester",155,false,"Round","L","USA",false);
		System.out.println(paramShoeLace22.brand+" | "+paramShoeLace22.color+" | "+paramShoeLace22.length+"cm | "+
			paramShoeLace22.material+" | $"+paramShoeLace22.price+" | Elastic="+paramShoeLace22.elastic+
			" | Type="+paramShoeLace22.type+" | Size="+paramShoeLace22.size+" | "+paramShoeLace22.country+" | Durable="+paramShoeLace22.durable);

		// paramShoeLace23
		ShoeLace paramShoeLace23 = new ShoeLace("UnderArmour","White",125,"Nylon",160,true,"Flat","M","USA",true);
		System.out.println(paramShoeLace23.brand+" | "+paramShoeLace23.color+" | "+paramShoeLace23.length+"cm | "+
			paramShoeLace23.material+" | $"+paramShoeLace23.price+" | Elastic="+paramShoeLace23.elastic+
			" | Type="+paramShoeLace23.type+" | Size="+paramShoeLace23.size+" | "+paramShoeLace23.country+" | Durable="+paramShoeLace23.durable);

		// paramShoeLace24
		ShoeLace paramShoeLace24 = new ShoeLace("Fila","Green",130,"Cotton",155,false,"Round","L","Italy",true);
		System.out.println(paramShoeLace24.brand+" | "+paramShoeLace24.color+" | "+paramShoeLace24.length+"cm | "+
			paramShoeLace24.material+" | $"+paramShoeLace24.price+" | Elastic="+paramShoeLace24.elastic+
			" | Type="+paramShoeLace24.type+" | Size="+paramShoeLace24.size+" | "+paramShoeLace24.country+" | Durable="+paramShoeLace24.durable);

		// paramShoeLace25
		ShoeLace paramShoeLace25 = new ShoeLace("Converse","Red",135,"Polyester",160,true,"Flat","M","USA",false);
		System.out.println(paramShoeLace25.brand+" | "+paramShoeLace25.color+" | "+paramShoeLace25.length+"cm | "+
			paramShoeLace25.material+" | $"+paramShoeLace25.price+" | Elastic="+paramShoeLace25.elastic+
			" | Type="+paramShoeLace25.type+" | Size="+paramShoeLace25.size+" | "+paramShoeLace25.country+" | Durable="+paramShoeLace25.durable);
    }
}