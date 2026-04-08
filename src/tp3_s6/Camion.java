/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_s6;

/**
 *
 * @author hp
 */
public class Camion extends Vehicule {
    private double chargeMax;
    public Camion(String mat , String mar , double chargeMax){
        super(mat,mar);
        this.chargeMax=chargeMax;
    }
    @Override
    public void stationner(){
        System.out.println("Le camion se gare dans une zone pour vehicule lourds");
    }
    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Charge maximale : " + chargeMax);
    }
    
}
