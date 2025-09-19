package app;
import model.*;

import javax.swing.*;

public class Aplicacion {

    public static void main (String[] args){
        Zoologico zoo= new Zoologico("Zoo Uku");

        Perro perro1 = new Perro(" asda", "123213");
        Gato gato1= new Gato("Michi", "2312423");
        Pez pez1= new Pez("Nemo", "54322234");
        Vaca vaca1= new Vaca("Lola", "45322134");
        Serpiente serp1 = new Serpiente("Sam", "2323213");


        String resultado1 = zoo.registrarAnimal(perro1);
        String resultado2 = zoo.registrarAnimal(gato1);
        String resultado3 = zoo.registrarAnimal(pez1);
        String resultado4 = zoo.registrarAnimal(vaca1);
        String resultado5 = zoo.registrarAnimal(perro1);


        JOptionPane.showMessageDialog(null,resultado1);
        JOptionPane.showMessageDialog(null,resultado2);
        JOptionPane.showMessageDialog(null,resultado3);
        JOptionPane.showMessageDialog(null,resultado4);
        JOptionPane.showMessageDialog(null,resultado5);


        perro1.hacerSonido();
        gato1.hacerSonido();
        pez1.hacerSonido();
        vaca1.hacerSonido();
        serp1.hacerSonido();


    }
}
