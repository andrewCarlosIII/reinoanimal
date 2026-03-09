package es.cifpcarlosiii.ed1damdist.tarea4;
//declaración de la clase animal
public class Animal {

    private String nombre;
//describo los metodos que tiene la clase animal
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    //Este metodo otine informacion del objeto nombre
    public String getNombre() {
        return nombre;
    }

// el metodo set nos permite introducir dale valores al nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
