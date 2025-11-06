package vp.bakeryproject;

public class Client {

	private String name;
	private String meal;

	public Client(String name) {
	   this.name = name;
	}

	public void addBread(String bread) {
	    this.meal = bread;
            System.out.printf("%s received his bread\n", getName());
            System.out.printf("%s's bread was a %s\n", getName(), 
                    this.meal);
            System.out.println();
	}

	public String getName() {
		return this.name;
	}

}