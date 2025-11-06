package vp.bakeryproject;

import java.util.ArrayList;
import java.util.Random;

public class Bakery {

	private String bread;
	private Girl seller;

	public Bakery() {
	}

	public void bakeBread() {
            
            Random random = new Random();
            
            //Have the list of clients to iterate through
            ArrayList<Client> clients = this.seller.getClients();
            
            //Make a list of bread the bakery can make
            //Source: https://thehappyfamilybakery.ie/top-10-breads-in-the-world/
            String[] breads = new String[] {"Baguette", "Pita bread", 
                   "Bagel", "Focaccia"};
            
            try {
              
                //Repeat for the number of clients the girl has
                for (int i = 0; i < clients.size(); i++) {
                    Thread.sleep(random.nextInt(10000));
                    this.bread = breads[random.nextInt(breads.length)];
                    this.seller.addBread(this.bread);
                    this.seller.deliverBread(clients.get(i), this.bread);
                }
                
            } catch (InterruptedException ex) {
                 System.out.println("Bakery was interrputed when making bread");
            }
	}

	public void registerSeller(Girl seller) {
	    this.seller = seller;
	}

}