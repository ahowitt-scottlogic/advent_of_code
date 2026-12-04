import java.util.List;

public class Day4 {

    // go through x -> length of input
    // check if letters overlap if split in xs
    //if no overlaps, x is your answer

    Data dataset = new Data();

    List<String> data = dataset.getDataDay4();

    List<String> data1 = List.of("rgbrgbrgbr\n" +
            "?rv\n" +
            "o??v???y\n" +
            "??bg?v??\n" +
            "??b?????\n" +
            "???");

    public void solve() {
        int instructions = 0;
        for (int i=0; i< data.size(); i++) {
            instructions = instructions + countInstructions(data.get(i));
        }
        System.out.println(instructions);
    }

    private int countInstructions(String input) {
        for (int x=1; x<input.length();x++){
            boolean check = true;
            for (int y=0; y<input.length(); y++) {
                int z=y+x;
                while (z<input.length()) {
                    if (input.charAt(z) != '?' && input.charAt(z) != input.charAt(y) && input.charAt(y) != '?'){
                        check=false;
                        break;
                    }
                    z = z+x;
                }
                if (!check){
                    break;
                }
            }
            if (check){
                return x;
            }
        }
        return input.length();
    }
}
