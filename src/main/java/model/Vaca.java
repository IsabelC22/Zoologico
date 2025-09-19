package model;

public class Vaca extends Animal{

    public Vaca(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    public void hacerSonido() {
        System.out.println("MUuU");
    }
}

