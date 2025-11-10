package com.s4m.poo.test;
import com.s4m.poo.basics.*;

import java.util.Scanner;
import com.s4m.poo.basics.Ordinateur;
import com.s4m.poo.basics.Stock;

public class TestStock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1️⃣ Créer un stock de 5 ordinateurs
        Stock stock = new Stock(3);

        // 2️⃣ Ajouter quelques ordinateurs
        stock.ajouterOrdinateur(new Ordinateur("Dell", "Inspiron", "Intel i5", 8, 512));
        stock.ajouterOrdinateur(new Ordinateur("HP", "Pavilion", "AMD Ryzen 5", 16, 1024));
        stock.ajouterOrdinateur(new Ordinateur("Apple", "MacBook", "M1", 8, 256));
        
        //afficher le stock
        
        stock.afficherStock();
        
        //rechercher un ordinateur
            //un ordinateur qui existe
        System.out.println(stock.rechercherOrdinateur("Apple", "MacBook"));
        	//un ordinateur qui n'ai existe pas
        System.out.println(stock.rechercherOrdinateur("Toshiba", "z1000"));

        //supprimer un ordinateur
        
        	//supprimer un ordinateur qui existe
        stock.supprimerOrdinateur("Apple", "MacBook");
        
            //afficher le stock apres suppression
        stock.afficherStock();
        
           // supprimer un ordinateur qui n'ai existe pas
        stock.supprimerOrdinateur("Toshiba", "z1000");
        

        
    }
}
