import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            String[][] tablero = ControlMatrices.crearTablero(null);
            ControlMatrices.rellenarTablero(tablero);
            System.out.println("Bienvenido a la Ajedrez");
            ControlMatrices.mostrarTablero(tablero);
            do {
                System.out.println("Indique las coordenada X de la ficha que quiere mover: ");
                int origenX = sc.nextInt();
                System.out.println("Ingrese la coordenada Y de origen de la ficha que quieres mover: ");
                int origenY = sc.nextInt();
                System.out.println("Ingrese la coordenada Y de Destino");
                int posY = sc.nextInt();
                System.out.println("Ingrese la posicion X de destino");
                int posX = sc.nextInt();
                ControlMatrices.moverFicha(tablero, origenY, origenX, posY, posX);
                ControlMatrices.mostrarTablero(tablero);
            } while (true);

        }
    }
}
