package model;

import java.util.ArrayList;

public class Zoologico {

    private String nombre;
    private ArrayList<Animal> listaAnimales;


    public Zoologico(String nombre) {
        this.nombre = nombre;
        this.listaAnimales = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Animal> getListaAnimales() {
        return listaAnimales;
    }

    public void setListaAnimales(ArrayList<Animal> listaAnimales) {
        this.listaAnimales = listaAnimales;
    }

    public String registrarAnimal(Animal nuevoAnimal) {

        String resultado = "";

        if (buscarAnimal(nuevoAnimal.getIdentificacion()) == null) {

            listaAnimales.add(nuevoAnimal);
            resultado = "El animal fue registrado";

        } else {
            resultado = "El animal ya existe";

        }
        return resultado;
    }

    public Animal buscarAnimal(String identificacion) {

        Animal animalEncontrado = null;
        for (Animal animal : listaAnimales){

            if (animal.getIdentificacion().equals(identificacion)){
                animalEncontrado= animal;
                break;
            }


        }
        return animalEncontrado;


    }



}


