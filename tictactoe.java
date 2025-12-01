import java.util.Scanner;
public class tictactoe {
    public static void main(String[] args) {
        String[][] grid = new String[3][3];
        boolean cont = true;
        while (cont) {
            startGame(grid);
            int round = 1;
            String player = "X";
            String move = "";
            Scanner in = new Scanner(System.in);
            int numMoves = 0;
            boolean isValid;

            while (round <= 9 && hasWin(grid).equals("none")) {
                isValid = false;
                System.out.println("Round " + round);
                display(grid);
                if (round % 2 == 0) player = "O";
                else player = "X";

                while (!isValid) {
                    System.out.println("\n" + player + ", Make your move (row,col): ");
                    move = in.nextLine();
                    isValid = validate(false, move, grid);
                }

                input(grid, move, player);
                numMoves++;
                round++;
            }
            if (round >= 9) {
                System.out.println("No one won.");
                System.out.println("Play again? Y/N: ");
                move = in.nextLine();
                isValid = validate(true, move, grid);
            } else {
            display(grid);
            System.out.println(hasWin(grid) + " WON!");
            display(grid);
            isValid = false;
            while (!isValid) {
                System.out.println("Play again? Y/N: ");
                move = in.nextLine();
                isValid = validate(true, move, grid);
            }
            if (move.toLowerCase().equals("y")) {
                cont = true;
            } else cont = false;
        }

        }

        
    }

    public static String hasWin(String[][] grid) {
        //check each row & each column
        for (int i = 0; i < grid.length; i++) {
            String first = grid[i][0];
            String sec = grid[i][1];
            String third = grid[i][2];
            if (!first.equals(" ") && first.equals(sec) && first.equals(third)) {
                return first;
            }
            if (!grid[0][i].equals(" ") && grid[0][i].equals(grid[1][i]) && grid[0][i].equals(grid[2][i])) {
                return first;
            }
        }

        //check diagonals
        String A0 = grid[0][0];
        String A2 = grid[0][2];
        String B1 = grid[1][1];
        String C0 = grid[2][0];
        String C2 = grid[2][2];

        if (!A0.equals(" ") && A0.equals(B1) && A0.equals(C2)) {
            return A0;
        }
        if (!A2.equals(" ") && A2.equals(B1) && A2.equals(C0)) {
            return A2;
        }

        return "none";
    }

    public static void input(String[][] grid, String move, String symbol) {
        int row = Integer.valueOf(move.substring(0, 1));
        int col = Integer.valueOf(move.substring(move.length()-1));
        grid[row][col] = symbol;
    }

    public static void display(String[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            System.out.println("");
            for (int col = 0; col < grid[0].length; col++) {
                System.out.print("[" + grid[row][col] + "]");
            }
        }
        System.out.println();
    }

    public static boolean validate(boolean isFinal, String move, String[][] grid) {
        boolean isValid = false;
        if (isFinal) {
            move = move.toLowerCase();
            if (move.equals("y") || move.equals("n")) isValid = true;
        } else {
            int row = Integer.valueOf(move.substring(0, 1));
            int col = Integer.valueOf(move.substring(move.length()-1));
            if (row < 3 && row >= 0 && col < 3 && col >= 0) {
                if (grid[row][col].equals(" ")) {
                    isValid = true;
                }
            }
    }
        if (!isValid) System.out.println("Please input a valid argument.");
        return isValid;
    }
    
    public static void startGame(String[][] grid) {
        for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[0].length; j++) {
                    grid[i][j] = " ";
                }
            }
    }
    
}