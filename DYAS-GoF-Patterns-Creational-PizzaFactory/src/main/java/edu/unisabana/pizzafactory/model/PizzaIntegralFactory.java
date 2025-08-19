package edu.unisabana.pizzafactory.model;

public class PizzaIntegralFactory implements PizzaFactory {
    @Override
    public PizzaProcess crearProcess() {
        return new PizzaProcessIntegral();
    }
}