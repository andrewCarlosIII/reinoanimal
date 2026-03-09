package es.cifpcarlosiii.ed1damdist.tarea4;

public class Perro extends Mamifero {
    // metodo reescrito de la clase principal animal
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }
    // metodo reescrito de la clase principal animal
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }
    // metodo reescrito de la clase principal animal
    @Override
    public String toString() {
        return "Perro{" +
                "nombre='" + getNombre() + '\'' +
                '}';
    }

    String ToString() {
        return this.getNombre();
    }

}
