class Ant {

    String color;
    int legs;
    boolean worker;

    Ant() {
		System.out.println("Default constructor invoked");
	}

    Ant(String color, int legs, boolean worker) {
        this.color = color;
        this.legs = legs;
        this.worker = worker;
    }
}