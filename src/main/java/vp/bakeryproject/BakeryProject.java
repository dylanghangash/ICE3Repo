/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package vp.bakeryproject;

/**
 *
 * @author dylan
 */

//comment to test collaborator commit

public class BakeryProject {

    public static void main(String[] args) {
        Girl littleGirl = new Girl(10);
        littleGirl.registerClient(new Client("John"));
        littleGirl.registerClient(new Client("Bob"));
        littleGirl.registerClient(new Client("Alex"));
        littleGirl.registerClient(new Client("Sam"));
        
        Bakery bakery = new Bakery();
        bakery.registerSeller(littleGirl);
        
        //Hand out the bread to the clients through the girl
        bakery.bakeBread();
        
        //See how much the girl made
        System.out.printf("The little girl has made: $%s CAD", 
                littleGirl.getRevenue());
        
    }
}
