package edu.unisabana.pizzafactory.model;

public class PizzaGruesaFactory implements PizzaFactory {
    @Override
    public PizzaProcess crearProcess() {
        return new PizzaProcessGruesa();
    }
}