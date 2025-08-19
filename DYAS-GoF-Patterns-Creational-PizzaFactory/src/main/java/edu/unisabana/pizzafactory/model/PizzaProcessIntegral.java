package edu.unisabana.pizzafactory.model;

public class PizzaProcessIntegral implements PizzaProcess {
    @Override
    public void amasar() {
        System.out.println("Amasando masa integral...");
    }

    @Override
    public void moldear(Tamano tam) {
        System.out.println("Moldeando pizza integral tamaño: " + tam);
    }

    @Override
    public void hornear() {
        System.out.println("Horneando pizza integral a 210°C...");
    }
}
