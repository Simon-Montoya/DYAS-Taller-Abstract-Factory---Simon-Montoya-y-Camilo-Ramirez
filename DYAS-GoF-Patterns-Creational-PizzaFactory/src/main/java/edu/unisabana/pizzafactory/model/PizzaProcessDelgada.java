package edu.unisabana.pizzafactory.model;

public class PizzaProcessDelgada implements PizzaProcess {

    @Override
    public void amasar() {
        System.out.println("Amasando masa delgada...");
    }

    @Override
    public void moldear(Tamano tam) {
        System.out.println("Moldeando pizza delgada tamaño: "+ tam );
    }

    @Override
    public void hornear() {
        System.out.println("Horneando pizza delgada a 220°C...");
    }
    
}
