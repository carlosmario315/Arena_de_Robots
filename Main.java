
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Robot> arena = new ArrayList<>();

        System.out.println("Cuántos robots van a participar? ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Robot " + i);

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Energía: ");
            Integer energia = scanner.nextInt();

            System.out.print("Ataque: ");
            Integer ataque = scanner.nextInt(); 
            scanner.nextLine();

            Robot nuevo = new Robot(nombre, energia, ataque);
            arena.add(nuevo);
        }
        
            int turno = 1;
            while (arena.size() > 1) { 
                System.out.println("===== Turno " + turno + " ===== ");

               for (int i = 0; i < arena.size(); i++) {
                    arena.get(i).mostrarEstado(i);
                }

                System.out.print("Número del robot que juega: ");
                    int posicion = scanner.nextInt();

                Robot actual = arena.get(posicion);

                System.out.println("1. Atacar");
                System.out.println("2. Reparar");
                System.out.println("Opción: ");
                int opción = scanner.nextInt();

                if (opción == 1) {

                System.out.print("Número del robot a atacar: ");
                int posObjetivo = scanner.nextInt();

                Robot objetivo = arena.get(posObjetivo);

                actual.atacar(objetivo);

                    if (objetivo.energia <= 0 ) {
                        System.out.println(objetivo.nombre + " quedó fuera del combate ");
                        arena.remove(objetivo);
                    }

            } else if (opción == 2) {
                actual.reparar();
            }

            turno++;

    }
    
            System.out.println("Ganador : " + arena.get(0).nombre);
    
        scanner.close();

    }
}