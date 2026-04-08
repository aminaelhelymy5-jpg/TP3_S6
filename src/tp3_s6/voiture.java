/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_s6;

/**
 *
 * @author hp
 */
public class voiture extends Vehicule {
    private int nbPortes;
    public voiture(String mat , String mar , int nbPortes){
        super(mat,mar);
        this.nbPortes=nbPortes;
    }
    @Override
    public void stationner(){
        System.out.println("La voiture se gare dans une palce standard");
    }
    @Override
    public void afficher(){
        super.afficher();
        System.out.println("nombre de portes est : " +nbPortes);
    }
}
