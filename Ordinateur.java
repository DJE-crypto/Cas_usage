package com.s4m.poo.basics;

public class Ordinateur {
    //les variable
	private String marque;
	private String model;
	private String processeur;
	private int ram ;
	private int stockage;
	
	// les constructeur
	
	public Ordinateur(String marque, String model, String processeur, int ram, int stockage) {
		super();
		this.marque = marque;
		this.model = model;
		this.processeur = processeur;
		this.ram = ram;
		this.stockage = stockage;
	}
	
	
	
	public Ordinateur() {
		super();
	}



	//les getters & setters
	
	public String getMarque() {
		return marque;
	}
	
	public void setMarque(String marque) {
		this.marque = marque;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getProcesseur() {
		return processeur;
	}
	public void setProcesseur(String processeur) {
		this.processeur = processeur;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public int getStockage() {
		return stockage;
	}
	public void setStockage(int stockage) {
		this.stockage = stockage;
	}



	
	public String afficherInfos() {
		return "Ordinateur [marque=" + marque + ", model=" + model + ", processeur=" + processeur + ", ram=" + ram
				+ ", stockage=" + stockage + "]";
	}
	
  	
	
	
}
