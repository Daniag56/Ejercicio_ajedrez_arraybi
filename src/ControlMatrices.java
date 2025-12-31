
import java.util.Arrays;

public class ControlMatrices {
    /**
     * 
     * @param tablero matriz que se encarga de crear un tablero de 8 x 8
     * @return tablero
     */
    public static String[][] crearTablero(String[][] tablero) {
        return tablero = new String[8][8];
    }
    /**
     * 
     * @param tablero matriz que se encarga de crear un tablero de 8 x 8
     * @return tablero relleno
     */
    public static String[][] rellenarTablero(String[][] tablero) {
        tablero[0] = new String[] { "br", "bn", "bb", "bq", "bk", "bb", "bn", "br" };
        tablero[1] = new String[] { "bp", "bp", "bp", "bp", "bp", "bp", "bp", "bp" };

        for (int i = 2; i <= 5; i++) {
            for (int j = 0; j < 8; j++) {
                tablero[i][j] = "--";

            }
        }

        tablero[6] = new String[] { "wp", "wp", "wp", "wp", "wp", "wp", "wp", "wp" };
        tablero[7] = new String[] { "wr", "wn", "wb", "wq", "wk", "wb", "wn", "wr" };
        return tablero;
    }
    /**
     * 
     * @param tablero matriz tablero
     * @return tablero
     */
    public static String[][] mostrarTablero(String[][] tablero){
        for (String[] strings : tablero) {
            System.out.println(Arrays.toString(strings));
        }
        return tablero;
    }
    /**
     * 
     * @param tablero
     * @param posX
     * @param posY
     * @return
     */
    public static String[][] moverFicha(String[][] tablero,int origenY,int origenX, int posY, int posX){
        if (!validarPos(origenX, origenY) || !validarPos(posX, posY)) {
            System.out.println("La posicion esta fuera del tablero");
            return tablero;
        }

        if (tablero[origenX][origenY].equals("--")) {
            System.out.println("en esta posicion no existe ninguna ficha");
            return tablero;
        }

        tablero[origenX][origenY]= tablero[posX][posY];
        tablero[origenX][origenY] = "--";
        return tablero;
    }

    public static boolean validarPos(int x, int y){
        return x >= 0 && x < 8 && y >= 0 && y < 8;
    }
}
