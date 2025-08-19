package edu.unisabana.pizzafactory.model;

import java.util.List;

public class PizzaMaker {
    private final PizzaFactory factory;

    public PizzaMaker(PizzaFactory factory) {
        this.factory = factory;
    }

    public void prepararPizza(List<String> ingredientes,Tamano tam) {
        PizzaProcess proceso = factory.crearProcess();
        proceso.amasar();
        proceso.moldear(tam);
        proceso.hornear();

        System.out.println("Ingredientes añadidos: " + ingredientes);
        System.out.println("¡Pizza lista!");
    }
}
