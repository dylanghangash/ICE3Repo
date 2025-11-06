package vp.bakeryproject;

import java.util.ArrayList;

public class Girl {

	private ArrayList<Client> clients;
	private String product;
        private double fee;
        private double revenue;

	public Girl(double fee) {
	   this.clients = new ArrayList<>();
           this.fee = fee;
	}
        
        public ArrayList<Client> getClients() {
            return this.clients;
        }

	public void registerClient(Client client) {
	     this.clients.add(client);
	}

	public void addBread(String bread) {
	     this.product = bread;
	}

	public void deliverBread(Client client, String bread) {
	     client.addBread(bread);
             this.revenue += this.fee;
	}
        
        public Double getRevenue() {
            return this.revenue;
        }

}