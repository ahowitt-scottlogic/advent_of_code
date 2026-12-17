import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7 {

    Data7 data7 = new Data7();

    ArrayList<String> data = data7.getData();

    Pattern pattern = Pattern.compile("[0-9]+,[0-9]+", Pattern.CASE_INSENSITIVE);

    public void solve() {
        ArrayList<String> listToCheck = new ArrayList<>();
        HashMap<String,String> map = fillInMap(data);
        listToCheck.addLast("SHOVEL");
        while (listToCheck.contains("SHOVEL")){
            String[] instructions = map.get(listToCheck.getLast()).split(" ");
            switch (instructions[0]) {
                case "between" -> {
                    String spot1 = instructions[1];
                    String spot2 = instructions[3];
                    Matcher spot1Match = pattern.matcher(map.get(spot1));
                    Matcher spot2Match = pattern.matcher(map.get(spot2));

                    if (!spot1Match.matches()) {
                        listToCheck.addLast(spot1);
                    }
                    if (!spot2Match.matches()) {
                        listToCheck.addLast(spot2);
                    }
                    if (spot1Match.matches() && spot2Match.matches()) {
                        String position = between(map.get(spot1),map.get(spot2));
                        map.put(listToCheck.getLast(),position);
                        listToCheck.removeLast();
                    }
                }
                case "at" -> {
                    map.put(listToCheck.getLast(),instructions[1]);
                    listToCheck.removeLast();
                }
                case null, default -> {
                    String spot = instructions[2];
                    Matcher spot1Match = pattern.matcher(map.get(spot));
                    if (!spot1Match.matches()) {
                        listToCheck.addLast(spot);
                    }
                    else {
                        String position = translation(instructions[0],map.get(spot));
                        map.put(listToCheck.getLast(),position);
                        listToCheck.removeLast();
                    }
                }
            }
        }
        System.out.println(map.get("SHOVEL"));
    }

    private HashMap<String,String> fillInMap(ArrayList<String> input) {
        HashMap<String,String> map = new HashMap<>();
        for (String string : input) {
            String[] ls = string.split(" is ");
            map.put(ls[0], ls[1]);
        }
        return map;
    }


    private String between(String pos1, String pos2) {
        int x1 = Integer.parseInt(pos1.split(",")[0]);
        int y1 = Integer.parseInt(pos1.split(",")[1]);
        int x2 = Integer.parseInt(pos2.split(",")[0]);
        int y2 = Integer.parseInt(pos2.split(",")[1]);

        int x = (x1 + x2)/2;
        int y = (y1 + y2)/2;

        return x + "," + y;
    }

    private String translation(String translation, String pos) {
        String[] splt = pos.split(",");
        String[] spltTrans = translation.split(",");
        int x = Integer.parseInt(splt[0]);
        int y = Integer.parseInt(splt[1]);
        int transX = Integer.parseInt(spltTrans[0]);
        int transY = Integer.parseInt(spltTrans[1]);

        int finalX = x + transX;
        int finalY = y + transY;

        return finalX + "," + finalY;
    }
}
