public class Day3Class {
    Data data = new Data();

    String day3Data = "data.getDataDay3()";
    int rowLength = 4;
    Character nextChar;
    Character currentChar;
    int boxes = 0;
    int boxSize = 0;

    public void solve() {
        for (int i=0; i< day3Data.length(); i++) {
            currentChar = day3Data.charAt(i);
            if (currentChar == '#') {
                boxes = boxes + findBoxes2(i);
            }
        }
        System.out.println(boxes);
    }

    private int findBoxes(int pos) {
        nextChar = day3Data.charAt(pos+1);
        boxSize = 1;
        char belowChar;
        char bottomRightChar;
        int x = pos+1;
        int numberBoxes = 0;
        while (nextChar != '\n') {
            belowChar = day3Data.charAt(pos+(boxSize*rowLength));
            bottomRightChar = day3Data.charAt(x+(boxSize*rowLength));
            if (nextChar == '#' && belowChar == '#' && bottomRightChar == '#' ) {
                numberBoxes++;
            }
            x++;
            boxSize++;
            nextChar = day3Data.charAt(x);
            if (x + (boxSize*rowLength) > day3Data.length()) {
                break;
            }
        }
        return numberBoxes;
    }

    private int findBoxes2(int pos) {
        nextChar = day3Data.charAt(pos+1);
        int boxSizeY;
        int boxSizeX = 0;
        char bottomLeftChar;
        char bottomRightChar;
        int x = pos+1;
        int numberBoxes = 0;
        while (x < day3Data.length()) {
            if (pos%rowLength - x%rowLength < 0) {
                boxSizeY = Math.abs(x % rowLength - pos % rowLength);
                nextChar = day3Data.charAt(x);
                if (x + boxSizeY * rowLength - boxSizeX < day3Data.length() && pos + boxSizeY * rowLength - boxSizeX >= 0 && pos%rowLength >= boxSizeX && x%rowLength >= boxSizeX) {
                    bottomLeftChar = day3Data.charAt(pos + boxSizeY * rowLength - boxSizeX);
                    bottomRightChar = day3Data.charAt(x + boxSizeY * rowLength - boxSizeX);
                    if (nextChar == '#' && bottomLeftChar == '#' && bottomRightChar == '#') {
                        numberBoxes++;
                    }
                }
            }
            x++;
            if (x % rowLength == 0) {
                boxSizeX++;
            }
        }
        return numberBoxes;
    }
}
