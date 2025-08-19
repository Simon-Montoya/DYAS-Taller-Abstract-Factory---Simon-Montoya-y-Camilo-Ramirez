package edu.unisabana.pizzafactory.model;

public class PizzaDelgadaFactory implements PizzaFactory {
    @Override
    public PizzaProcess crearProcess() {
        return new PizzaProcessDelgada();
    }
}