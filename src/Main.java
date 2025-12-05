import ucn.*;

public class Main {
    public static void main(String[] args) {

        String[][] matrix = readInput();
        int totalRolls = calculateRollsPart1(matrix);

        System.out.println("The total rolls of paper the can be removed is: " + totalRolls);

    }

    private static int calculateRollsPart1(String[][] matrix) {

        int totalRolls = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {

                if (matrix[i][j].equalsIgnoreCase("@")) {
                    if (canRemovePaper(matrix, i, j)) totalRolls++;
                }
            }
        }

        return totalRolls;
    }

    private static int calculateRollsPart2(String[][] matrix) {

        int totalRolls = 0;
        int papersRemoved;
        do {
            papersRemoved = 0;
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {

                    if (matrix[i][j].equalsIgnoreCase("@")) {
                        if (canRemovePaper(matrix, i, j)) {
                            matrix[i][j] = ".";
                            papersRemoved++;
                        }
                    }
                }
            }
            totalRolls += papersRemoved;
        } while (papersRemoved > 0);

        return totalRolls;
    }

    private static boolean canRemovePaper(String[][] matrix, int posX, int posY) {

        //NOTE: I could think of a better way to do this, but i was lazy :)

        int rollesAround = 0;
        //ARRIBA
        try {
            if (matrix[posX+1][posY].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}
        //ABAJO
        try {
            if (matrix[posX-1][posY].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}
        //IZQUEIRDA
        try {
            if (matrix[posX][posY+1].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}
        //DERECHA
        try {
            if (matrix[posX][posY-1].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}
        //ARRIBA IZQ
        try {
            if (matrix[posX+1][posY+1].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}
        //ARRIBA DER
        try {
            if (matrix[posX+1][posY-1].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}
        //ABAJO IZQ
        try {
            if (matrix[posX-1][posY+1].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}
        //ABAJO DER
        try {
            if (matrix[posX-1][posY-1].equalsIgnoreCase("@")) rollesAround++;
        } catch (IndexOutOfBoundsException _) {}

        return rollesAround < 4;

    }

    private static String[][] readInput() {

        In input = new In("input.txt");

        String[][] fila = new String[140][];
        int arrow = 0;
        while (!input.isEmpty()) {

            String[] line = input.readLine().split("");
            fila[arrow] = line;
            arrow++;
        }

        return fila;
    }
}