import java.io.FileReader;
import java.util.Scanner;

/**
 *  Driver class
 */
public class Crossword {

    public static void main(String[] args) {

        /**
         * Declare and initialise objects
         * allow user input
         */
        Scanner sc = new Scanner(System.in);

        /**
         * Method to display message
         */
        displayWelcomeMessage();

        /**
         * Declare and initialise variable
         * choose wich puzzle they want
         */
        int choice = choosePuzzle(sc);
        /**
         * Array wich store crossword puzzle
         */
        char[][] puzzle = loadCrosswordFromFile(choice);

        /**
         * Method to load clues from file in array
         */
        loadCluesFromFile(sc, choice, puzzle);

    }

    /**
     * Method that load crossword board into array and returns array. Also print the puzzle
     * @param choice which puzzle they want
     * @return puzzle array
     */
    public static char[][] loadCrosswordFromFile(int choice) {

        if(choice == 1) {
            try {
                FileReader fr = new FileReader("crossword_puzzle_5_5.txt");
                Scanner in = new Scanner(fr);

                int row = in.nextInt();
                int col = in.nextInt();

                char[][] puzzle = new char[row][col];

                loadPuzzle(in, puzzle);
                printPuzzle(puzzle);
                return puzzle;
            } catch (Exception e) {
                System.err.println("Trouble finding crossword file");
                return null;
            }
        } else {
            try {
                FileReader fr = new FileReader("crossword_puzzle_9_9.txt");
                Scanner in = new Scanner(fr);

                int row = in.nextInt();
                int col = in.nextInt();

                char[][] puzzle = new char[row][col];

                loadPuzzle(in, puzzle);
                printPuzzle(puzzle);
                return puzzle;
            } catch (Exception e) {
                System.err.println("Trouble finding crossword file");
                return null;
            }
        }
    }

    /**
     * Method to load informations into puzzle array
     * @param in so can raed from file
     * @param puzzle array
     */
    private static void loadPuzzle(Scanner in, char[][] puzzle) {

        int i = 0;
        int j = 0;

        while(in.hasNext()){
            char puzzlePiece = in.next().charAt(0);

            puzzle[i][j] = puzzlePiece;

            j++;

            if(j == puzzle[i].length){
                i++;
                j = 0;
            }
        }
    }

    /**
     * Method to print puzzle board
     * @param puzzle array
     */
    public static void printPuzzle(char[][] puzzle) {

        System.out.println("""
                📊 CURRENT PUZZLE 
                ##################""");

        System.out.print("  1 ");
        for (int a = 2; a <= puzzle.length; a++) {
            System.out.printf("%d ", a);
        }
        System.out.println();
        System.out.print("  __");
        for (int a = 2; a <= puzzle.length; a++) {
            System.out.print("__");
        }
        System.out.println();
        for (int i = 0; i < puzzle.length; i++) {
            System.out.printf("%d| ", (i+1));
            for (int j = 0; j < puzzle[i].length; j++) {
                System.out.printf(puzzle[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    /**
     * Method to display heder and welcome message
     */
    public static void displayWelcomeMessage() {

        System.out.println("*******************************************************************\n" +
                "* Program: Crossword.java\n" +
                "* Date: December 19.2025\n" +
                "* Purpose: Implement a beginner-level crossword puzzle game\n" +
                "*          that loads puzzles and clues from files and\n" +
                "*          allows interactive user play.\n" +
                "* Author: Jurica Dragun, University of Bridgeport\n" +
                "* Course: Introduction to Computing 1 with Java\n" +
                "*******************************************************************\n");

        System.out.println("""
                ====================================
                ⭐WELCOME TO YOUR CROSSWORD PUZZLE⭐
                ====================================
                
                Choose your puzzle size:
                1️⃣ - 5x5 (BEGINNER)⭐
                2️⃣ - 9X9 (ADVANCED)⭐
                """);
    }

    /**
     * Method to ask user which puzzle they want
     * @param sc to allow user input
     * @return int to show which crossword
     */
    public static int choosePuzzle(Scanner sc) {
        System.out.print("Enter your choice (1 or 2): ");
        if(sc.hasNextInt()) {
            int choice = sc.nextInt();
            if(choice == 1) {
                return 1;
            }
            else if(choice == 2) {
                return 2;
            } else {
                System.out.println("Invalid choice. Try again. ");
                sc.nextLine();
                return choosePuzzle(sc);
            }
        }
        else {
            System.out.println("Invalid choice. Try again. ");
            sc.nextLine();
            return choosePuzzle(sc);
        }
    }

    /**
     * Method to load clues form file, store in array, print and ask for answer
     * @param sc user input
     * @param choice int which crossword they playing
     * @param puzzle integer
     */
    public static void loadCluesFromFile(Scanner sc, int choice, char[][]  puzzle) {

        if (choice == 1) {
            try {
                FileReader fr = new FileReader("crossword_puzzle_5_5_clues.txt");
                Scanner in = new Scanner(fr);

                Clue[] clues = new Clue[in.nextInt()];

                loadClues(in, clues);
                printClues(clues);
                checkAnswer(sc, clues, puzzle);

            } catch (Exception e) {
                System.err.println("Trouble finding crossword file");
            }
        } else {
            try {
                FileReader fr = new FileReader("crossword_puzzle_9_9_clues.txt");
                Scanner in = new Scanner(fr);

                Clue[] clues = new Clue[in.nextInt()];

                loadClues(in, clues);
                printClues(clues);
                checkAnswer(sc, clues, puzzle);
            } catch (Exception e) {
                System.err.println("Trouble finding crossword file");
            }
        }
    }

    /**
     * Method to load the cluesinto array
     * @param in scanner to read form file
     * @param clues array of clues class
     */
    public static void loadClues(Scanner in, Clue[] clues) {
        int i = 0;
        while(in.hasNextLine()){
            String line = in.nextLine();

            Scanner lineScanner = new Scanner(line);
            while(lineScanner.hasNext()){
                char direction = lineScanner.next().charAt(0);
                int row = lineScanner.nextInt();
                int col = lineScanner.nextInt();
                String answer = lineScanner.next();
                String clue3 = lineScanner.nextLine();
                Clue c = new Clue(direction, row, col, answer, clue3);

                clues[i++] = c;
            }
        }
    }

    /**
     * Method to print clues
     * @param clues array of the clue class
     */
    public static void printClues(Clue[] clues) {
        System.out.println("""
                ================================
                          CLUES
                ================================""");
        for (int i = 0; i < clues.length; i++) {
            if (clues[i].getSolved()){
                continue;
            } else {
                System.out.printf("%d) %s%n", (i+1), clues[i]);
            }
        }
        System.out.println();
    }

    /**
     * Method to ask user which clue they want and answer
     * @param sc allow user input
     * @param clues array of clue classs
     * @return value they want to answer
     */
    public static int pickClue(Scanner sc, Clue [] clues) {
        System.out.printf("Which clue would you like to do? (1-%d): ", clues.length);
        if (sc.hasNextInt()) {
            int clueTry = sc.nextInt();

            if (clueTry < 1 || clueTry > clues.length) {
                System.out.println("Invalid clue number. Try again. ");
                return pickClue(sc, clues);
            }
            if (clues[clueTry - 1].getSolved()) {
                System.out.println("This clue has already been solved. Pick new one:");
                return pickClue(sc, clues);
            } else {
                return clueTry - 1;
            }
        } else {
            System.out.println("Invalid clue number. Try again. ");
            sc.nextLine();
            return pickClue(sc, clues);
        }
    }

    /**
     * Method to check is answer is correct and if its right print board for that
     * @param sc allow user input
     * @param clues array of user defined class
     * @param puzzle array to store crossword board
     */
    public static void checkAnswer(Scanner sc, Clue[] clues, char[][] puzzle) {
        Clue clue1 = clues[pickClue(sc, clues)];
        System.out.print("What is your answer? ");
        sc.nextLine();
        String answer = sc.nextLine();
        if(answer.equalsIgnoreCase(clue1.getAnswer())){
            System.out.println("Correct!");
            editCross(clue1, puzzle);
            clue1.solved(true);
        } else {
            System.out.println("Wrong!");
            printPuzzle(puzzle);
        }

        for (int i = 0; i < clues.length; i++) {
            if (!clues[i].getSolved()){
                printClues(clues);
                checkAnswer(sc, clues, puzzle);
                return;
            }
        }
        System.out.println("🎆Puzzle complete!🎆 Good job!");
    }

    /**
     * Method to edit and print new crossword with value in it if is correct
     * @param clue1 instance of user defined class
     * @param puzzle array of crossword board
     */
    public static void editCross(Clue clue1, char[][] puzzle) {
        int row = clue1.getRow() - 1;
        int col = clue1.getCol() - 1;
        if ( clue1.getDirection() == 'H'){
            for ( int i = 0; i < (clue1.getAnswer().length()); i++){
                puzzle[row][col++] = clue1.getAnswer().charAt(i);
            }
        } else {
            for ( int i = 0; i < (clue1.getAnswer().length()); i++){
                puzzle [row++][col] = clue1.getAnswer().charAt(i);
            }
        }
        printPuzzle(puzzle);
    }
}
