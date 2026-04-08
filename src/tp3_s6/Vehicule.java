/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_s6;

/**
 *
 * @author hp
 */
public class Vehicule {
    protected String matricule;
    protected String marque;
    public Vehicule(String mat , String mar){
        matricule = mat;
        marque = mar;
    }
    public void stationner(){
        System.out.println("Le véhicule se gare dans le parking");
    }
    public void afficher(){
        System.out.println("Matricule : "+matricule+" ,Marque : "+marque);
    }
}
