package matermatika;

import matermatika.Matermatika;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class MatermatikaBeraksi {
    
    public static void main(String[]args){
        
        Matermatika Mtk = new Matermatika();
        
        System.out.println("Pertambahan 20+10 = 30"+ Mtk.pertambahan(20, 10));
        System.out.println("Pengurungan 10-5 = 5" + Mtk.pengurangan(10, 5));
        System.out.println("Perkalian 10*3 = 30" + Mtk.perkalian(10, 3));
        System.out.println("Pembagian 21/2 = 10" + Mtk.Pembagian(21, 2));
    }
}
=