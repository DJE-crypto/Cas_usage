package com.s4m.poo.basics;

public class Stock {
    //les variables
	private Ordinateur tableau[];
	private int nbOrdinateurs;
	//le constructeur
	public  Stock(int n) {
		this.tableau= new Ordinateur[n];	
		this.nbOrdinateurs = 0;
	}
	
	
	//Méthode ajouterOrdinateur(Ordinateur o) : ajoute un ordinateur au stock si de la place est disponible
	
	 public void ajouterOrdinateur(Ordinateur O) {
		 if(nbOrdinateurs < tableau.length) {
			 tableau[nbOrdinateurs] = O;
			 nbOrdinateurs +=1;
		 }
		 else {
			 System.out.println("Pas de place disponible !");
		 }
	 }
	 
	 public void afficherStock() {
		 System.out.println("afficher le stock");
		 for(int i=0 ; i<nbOrdinateurs ; i++) {
			 System.out.println(this.tableau[i].afficherInfos());
		 }
	 }
	 
	 public boolean rechercherOrdinateur(String marque, String modele) {
		 for(int i=0 ; i<nbOrdinateurs ; i++) {
			 if(tableau[i].getMarque().equalsIgnoreCase(marque)  && tableau[i].getModel().equalsIgnoreCase(modele)) {
				 return true;
			 }
		 }
			 return false;
	 }
	 
	 public void supprimerOrdinateur(String marque, String modele) {
		 if(this.rechercherOrdinateur( marque, modele) == false )
			System.out.println("cette refairance n existe pas");
	    else {
	    	int i =0;
	    	
		 while(!tableau[i].getMarque().equalsIgnoreCase(marque)  && !tableau[i].getModel().equalsIgnoreCase(modele)) {
			 i+=1;
			 
		 }
		 
		 int k= i+1;
		 
		 for(int j =i; j<nbOrdinateurs-1;j++) {
			 tableau[j] = tableau[k];
			 k+=1;
		 }
		 tableau[nbOrdinateurs-1] = null;
		 nbOrdinateurs = nbOrdinateurs -1;
		 System.out.println("l'ordinateur" +marque+" "+ modele+" a ete supprimer avec succè");
	 }

	 }
	 
	 
	 
	 
}
