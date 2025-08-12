import java.util.ArrayList;

class Animal {
    String nombre;
    String especie;
    int edad;

    public Animal(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void mostrar() {
        System.out.println(nombre + " - " + especie + " - " + edad + " años");
    }
}

class Prueba {
    String nombre;
    String descripcion;

    public Prueba(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public void mostrar() {
        System.out.println(nombre + " - " + descripcion);
    }
}

class Resultado {
    Animal animal;
    Prueba prueba;
    String valor;

    public Resultado(Animal animal, Prueba prueba, String valor) {
        this.animal = animal;
        this.prueba = prueba;
        this.valor = valor;
    }

    public void mostrar() {
        System.out.println(animal.nombre + " (" + animal.especie + ") -> " + prueba.nombre + ": " + valor);
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<>();
        ArrayList<Prueba> pruebas = new ArrayList<>();
        ArrayList<Resultado> resultados = new ArrayList<>();

        Animal a1 = new Animal("Toby", "Perro", 4);
        Animal a2 = new Animal("Luna", "Gato", 2);
        animales.add(a1);
        animales.add(a2);

        Prueba p1 = new Prueba("Sangre", "Revisión general");
        Prueba p2 = new Prueba("Orina", "Chequeo infecciones");
        pruebas.add(p1);
        pruebas.add(p2);

        resultados.add(new Resultado(a1, p1, "Normal"));
        resultados.add(new Resultado(a2, p2, "Infección leve"));

        System.out.println("Animales:");
        for (Animal a : animales) {
            a.mostrar();
        }

        System.out.println("\nPruebas:");
        for (Prueba p : pruebas) {
            p.mostrar();
        }

        System.out.println("\nResultados:");
        for (Resultado r : resultados) {
            r.mostrar();
        }
    }
}
