package model;

import java.util.ArrayList;

public class Perro extends Animal {
    public Perro(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    public void hacerSonido() {
        System.out.println("Guau");
    }
}
