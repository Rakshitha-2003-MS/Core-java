class Pocket {

    String type;
    String material;
    int capacity;

    Pocket() {
		System.out.println("Default constructor invoked");
	}

    Pocket(String type, String material, int capacity) {
        this.type = type;
        this.material = material;
        this.capacity = capacity;
    }
}