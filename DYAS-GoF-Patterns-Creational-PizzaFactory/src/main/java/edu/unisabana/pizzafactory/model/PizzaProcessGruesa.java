package edu.unisabana.pizzafactory.model;

public class PizzaProcessGruesa implements PizzaProcess {

    @Override
    public void amasar() {
        System.out.println("Amasando masa gruesa...");
    }

    @Override
    public void moldear(Tamano tam) {
        System.out.println("Moldeando pizza gruesa tamaño: "+ tam);
    }

    @Override
    public void hornear() {
        System.out.println("Horneando pizza gruesa a 200°C...");
    }
    
}
