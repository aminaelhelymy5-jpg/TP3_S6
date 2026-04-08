/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3_s6;

/**
 *
 * @author hp
 */
public class Moto extends Vehicule{
    private boolean avecCasque;
    public Moto(boolean avecCasque , String mat , String mar){
        super(mat , mar);
        this.avecCasque= avecCasque;
    }
    @Override
    public void stationner(){
        System.out.println("La moto se gare dans une place reservee aux deux roues");
    }
    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Avec casque : " + avecCasque);
    }
}
