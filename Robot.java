

public class Robot {
    
    String nombre; 
    Integer energia; 
    Integer ataque; 
    Integer reparaciones; 

    public Robot(String nombre, Integer energia, Integer ataque) {
        this.nombre = nombre;
        this.energia = energia; 
        this.ataque = ataque; 
        this.reparaciones = 2; 
    }

    public void atacar(Robot otro) {
        otro.energia = otro.energia - this.ataque;
        System.out.println(this.nombre + " atacó a " + otro.nombre + " y le hizo " + this.ataque + " de daño y lo dejo a " + otro.energia + " de vida ");
    }


    public void reparar () {
        if (this.reparaciones > 0 ) {
            this.energia += this.reparaciones + 20;
            reparaciones = reparaciones -1;
            System.out.println(nombre + " se reparó: +20 de enrgía. Ahora tiene " + energia + " (le quedan " + reparaciones + "reparaciones) ");
        } else {
            System.out.println(nombre + " ya no tiene reparaciones disponibles ");
        }
    }

    public void mostrarEstado(int posicion) {
        System.out.println(
            " Posición: " + posicion +
            " | Nombre: " + nombre + 
            " | Energia: " + energia + 
            " | Ataque: " + ataque + 
            " | Reparaciones: " + reparaciones 
        );
    }


}

