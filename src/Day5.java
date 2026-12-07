import java.util.ArrayList;
import java.util.List;

public class Day5 {
    List<String> input = List.of("[*6]", "[4]", "[oct]", "[7]", "[bksp]", "[*9]", "[1->9]", "[/2]", "[0->9]");

    ArrayList<Integer> outList = new ArrayList<>(List.of());
    
    public void solve(){
        Integer number = 0;
        int sum = 0;
        for(int x=0; x< input.size(); x++) {
            Integer numberx = 0;
            numberx = button(input.get(x),0);
            for(int y=0; y< input.size(); y++){
                Integer numbery = button(input.get(y),numberx);
                for(int z=0; z< input.size(); z++) {
                    Integer numberz = button(input.get(z),numbery);
                    if (!outList.contains(numberz) && numberz<10000) {
                        sum = sum + numberz;
                        outList.add(numberz);
                    }
                }
            }
        }

        boolean bool = true;

        while (bool) {
            bool = false;
            int length = outList.size();
            for(int i=0; i<length; i++) {
                for(int a=0; a< input.size();a++){
                    Integer out = button(input.get(a),outList.get(i));
                    if (!outList.contains(out) && out<10000) {
                        sum = sum + out;
                        outList.add(out);
                        bool = true;
                    }
                }
            }
        }

        System.out.println(sum);
    }

    private Integer button(String buttonPressed,Integer number) {
        if (buttonPressed.contains("*")) {
            String num = String.valueOf(buttonPressed.charAt(2));
            int inNum = Integer.parseInt(num);
            number = number * inNum;
        } else if (buttonPressed.contains("/")) {
            String num = String.valueOf(buttonPressed.charAt(2));
            int inNum = Integer.parseInt(num);
            number = number / inNum;
        } else if (buttonPressed.contains("->")) {
            char replacedNum = buttonPressed.charAt(1);
            char replaceeNum = buttonPressed.charAt(4);
            String temp = number.toString();
            number = Integer.parseInt(temp.replace(replacedNum,replaceeNum));
        } else if(buttonPressed.contains("oct")){
            number = Integer.parseInt(Integer.toOctalString(number));
        } else if(buttonPressed.contains("bksp")) {
            String temp = number.toString();
            temp = temp.substring(0,temp.length()-1);
            if (temp == "") {
                number = 0;
            }
            else {
                number = Integer.parseInt(temp);
            }
        } else {
            char inNum = buttonPressed.charAt(1);
            String temp = number.toString() + inNum;
            number = Integer.parseInt(temp);
        }
        return number;
    }



}


// make a list based off the first three, go through list and do each opperation to each number, repeat until no new numbers form