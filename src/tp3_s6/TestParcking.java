/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_s6;

/**
 *
 * @author hp
 */
public class TestParcking {
     public static void main(String[] args) {
    Vehicule[] v = new Vehicule[4];
    v[0] = new voiture("Mercedece","M2023",4);
    v[1] = new voiture("BMW","M2020",2);
    v[2] = new Moto(true,"Mercedece","M2025");
    v[3] = new Camion("Mercedece","M218",200.9);
    for (int i = 0; i < v.length; i++) {
        v[i].stationner();
        v[i].afficher();
        System.out.println("#####");
    }
    System.out.println("juste les voitures : ");
    for (int i = 0; i < v.length; i++) {
        if (v[i] instanceof voiture) {
            v[i].afficher();
            System.out.println("#####");
        }
    }
    Vehicule x = new Moto(true ,"11C22", "Yamaha");

        if (x instanceof voiture) {
            voiture v1 = (voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Erreur : impossible de caster Moto en Voiture !");
        }
        
}
}
