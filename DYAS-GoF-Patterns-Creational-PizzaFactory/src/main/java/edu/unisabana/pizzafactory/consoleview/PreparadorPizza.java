package edu.unisabana.pizzafactory.consoleview;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.unisabana.pizzafactory.model.ExcepcionParametrosInvalidos;
import edu.unisabana.pizzafactory.model.Ingrediente;
import edu.unisabana.pizzafactory.model.PizzaFactory;
import edu.unisabana.pizzafactory.model.PizzaGruesaFactory;
import edu.unisabana.pizzafactory.model.PizzaProcess;
import edu.unisabana.pizzafactory.model.Tamano;

public class PreparadorPizza {
    private final PizzaFactory fabrica;

    public static void main(String args[]) {
        try {
            Ingrediente[] ingredientes = new Ingrediente[]{
                new Ingrediente("queso", 1),
                new Ingrediente("jamon", 2)
            };

        
            PizzaFactory fabrica = new PizzaGruesaFactory();

            
            PreparadorPizza pp = new PreparadorPizza(fabrica);

            pp.prepararPizza(ingredientes,Tamano.MEDIANO);

        } catch (ExcepcionParametrosInvalidos ex) {
            Logger.getLogger(PreparadorPizza.class.getName())
                  .log(Level.SEVERE, "Problema en la preparacion de la Pizza", ex);
        }
    }

    public PreparadorPizza(PizzaFactory fabrica) {
        this.fabrica = fabrica;
    }

    public void prepararPizza(Ingrediente[] ingredientes, Tamano tam)
        throws ExcepcionParametrosInvalidos {
        PizzaProcess process = fabrica.crearProcess();

        process.amasar();
        process.moldear(tam); 
        aplicarIngredientes(ingredientes);
        process.hornear();
    }

    private void aplicarIngredientes(Ingrediente[] ingredientes) {
        Logger.getLogger(PreparadorPizza.class.getName())
              .log(Level.INFO, "APLICANDO INGREDIENTES!:{0}", Arrays.toString(ingredientes));
    }
}
