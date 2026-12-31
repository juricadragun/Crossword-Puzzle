/**
 * User defined class to store aspects of class
 */
public class Clue {

    // Fields for class
    private char direction;
    private int row;
    private int col;
    private String answer;
    private  String clue3;
    private boolean solved = false;

    /**
     * Give the fields values
     * @param direction of clues
     * @param row start  of clue
     * @param col start of column
     * @param answer for th eclue
     * @param clue3 clue
     */
    public Clue(char direction, int row, int col, String answer, String clue3) {
        this.direction = direction;
        this.row = row;
        this.col = col;
        this.answer = answer;
        this.clue3 = clue3;
    }

    /**
     * Method to return answer
     * @return answer from clue
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Get method to get direction
     * @return direction of clue
     */
    public  char getDirection() {
        return direction;
    }

    /**
     * Method to return row that clue starts
     * @return clue starts
     */
    public int getRow() {
        return row;
    }

    /**
     * Method to return column that clue starts
     * @return column starts
     */
    public int getCol() {
        return col;
    }

    /**
     * Method to see if its solved
     * @param solved its been solved or not
     */
    public void solved(boolean solved) {
        this.solved = solved;
    }

    /**
     * Method to return value of solved ones
     * @return value of solved ones
     */
    public boolean getSolved() {
        return solved;
    }

    /**
     * toString to return empty string or the clue
     * @return formated string
     */
    public String toString() {
        if (solved) {
            return String.format("");
        } else {
            return String.format("(%c, %d, %d) %s", direction, row, col, clue3);
        }
    }
}
