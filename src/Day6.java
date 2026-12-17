import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class Day6 {

    List<String> input;
    Data6 in = new Data6();
    ArrayList<String> data = in.getData();


    public void solve() {
        HashMap<Integer, ArrayList<Integer>> map = gridSize(data);
        int corner = getCorner(map);
        int gridSize = (int) Math.sqrt(map.size());
        int currentSquare = corner;
        int nextSquare = corner;
        for (int i=1; i< (gridSize+1)/2; i++) {
            nextSquare = nextSquare(map,currentSquare);
            currentSquare = nextSquare;
        }
        System.out.println(currentSquare);
    }

    public void solve2(){
        HashMap<Integer, ArrayList<Integer>> map = gridSize(data);
        HashMap<Integer,String> out = createGrid(map);
        System.out.println(out.get(1));
        System.out.println(out.get(2));
        System.out.println(out.get(3));
        System.out.println(out.get(2026));
    }

    private int nextSquare(HashMap<Integer, ArrayList<Integer>> map, int currentSquare) {
        ArrayList<Integer> vals = map.get(currentSquare);
        int left = vals.getFirst();
        int right = vals.getLast();
        ArrayList<Integer> valsLeft = map.get(left);
        ArrayList<Integer> valsRight = map.get(right);
        valsLeft.removeAll(List.of(currentSquare));
        valsRight.removeAll(List.of(currentSquare));
        int out = 0;
        for (int ints : valsLeft) {
            if (valsRight.contains(ints)) {
                out = ints;
            }
        }

        ArrayList<Integer> valsOut = map.get(out);
        valsOut.removeAll(List.of(left,right));
        map.put(out,valsOut);
        return out;

    }

    private int getCorner(HashMap<Integer, ArrayList<Integer>> map) {
        ArrayList<Integer> list = new ArrayList<>();
        for (Map.Entry<Integer, ArrayList<Integer>> entry : map.entrySet()) {
            if (entry.getValue().size() == 2) {
                list.addLast(entry.getKey());
            }
        }
        return list.get(3);
    }

    private HashMap<Integer, String> createGrid(HashMap<Integer, ArrayList<Integer>> map) {
        int corner = getCorner(map);
        HashMap<Integer, String> output = new HashMap<>();
        ArrayList<Integer> nextRow = new ArrayList<>();
        int value = 0;
        int length = (int) Math.sqrt(map.size());

        for (int i = 0; i<length; i++) {
            for (int x = 0; x<length; x++) {
                if (i == 0) {
                    if (x == 0) {
                        output.put(corner, "1,1");
                        ArrayList<Integer> connections = map.get(corner);
                        value = connections.getFirst();
                        nextRow.addLast(connections.getLast());
                    } else if (x == length - 2) {
                        output.put(value, (x+1) + "," + (i+1));
                        ArrayList<Integer> connections = map.get(value);
                        int startingVal = value;
                        for (int connected : connections) {
                            ArrayList<Integer> list = map.get(connected);
                            if (list.size() == 2 && connected != startingVal && !output.containsKey(connected)) {
                                value = connected;
                            } else if (connected != startingVal && !output.containsKey(connected)) {
                                nextRow.addLast(connected);
                            }
                        }
                    } else if (x == length - 1) {
                        output.put(value, (x+1) + "," + (i+1));
                        ArrayList<Integer> connections = map.get(value);
                        for (int connected : connections) {
                            if (connected != value && !output.containsKey(connected)) {
                                nextRow.addLast(connected);
                            }
                        }
                    } else {
                        output.put(value, (x+1) + "," + (i+1));
                        ArrayList<Integer> connections = map.get(value);
                        int startingVal = value;
                        for (int connected : connections) {
                            ArrayList<Integer> list = map.get(connected);
                            if (list.size() == 3 && connected != startingVal && !output.containsKey(connected)) {
                                value = connected;
                            } else if (connected != startingVal && !output.containsKey(connected)) {
                                nextRow.addLast(connected);
                            }
                        }
                    }
                } else if (i==length-1) {
                    value = nextRow.get(x);
                    output.put(value,(x+1) + "," + (i+1));
                }
                else {
                    value = nextRow.get(x);
                    if (x == length - 2) {
                        output.put(value, (x+1) + "," + (i+1));
                        ArrayList<Integer> connections = map.get(value);
                        for (int connected : connections) {
                            if (connected != value && connected != nextRow.get(x + 1) && !output.containsKey(connected)) {
                                nextRow.set(x,connected);
                            }
                        }
                    } else if (x == length - 1) {
                        output.put(value, (x+1) + "," + (i+1));
                        ArrayList<Integer> connections = map.get(value);
                        for (int connected : connections) {
                            if (connected != value && !output.containsKey(connected)) {
                                nextRow.set(x,connected);
                            }
                        }
                    } else {
                        output.put(value, (x+1) + "," + (i+1));
                        ArrayList<Integer> connections = map.get(value);
                        for (int connected : connections) {
                            if (connected != value && connected != nextRow.get(x + 1) && !output.containsKey(connected)) {
                                nextRow.set(x,connected);
                            }
                        }
                    }
                }
            }
        }

        return output;
        // go through the first row, taking the value and adding it to the map
        // find the value directly below and add it to a list
        // move to the next value (size 3)
        // once you reach the end, go through the list we created and look through those values, add to the map, add the ones below to the list,
        // repeat until you reach 1 before the end
        // for the final row just add the list to the map
    }

    private HashMap<Integer, ArrayList<Integer>> gridSize(List<String> input) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        ArrayList<Integer> ids = new ArrayList<Integer>(List.of());
        for(int i=0; i<input.size();i++){
            String instruction = input.get(i);
            ArrayList<String> list = new ArrayList<>(List.of(instruction.split("-")));
            ArrayList<String> list2 = new ArrayList<>(List.of(list.get(1).split(",")));
            list.addAll(list2);
            list.remove(1);
            for (String string : list) {
                if (!ids.contains(Integer.parseInt(string))) {
                    ids.add(Integer.valueOf(string));
                    map.put(Integer.parseInt(string),new ArrayList<>(List.of()));
                }
                if (!string.equals(list.getFirst())) {
                    ArrayList<Integer> mapVals = map.get(Integer.parseInt(string));

                    mapVals.removeAll(List.of(Integer.parseInt(list.getFirst())));
                    mapVals.add(Integer.parseInt(list.getFirst()));

                    map.put(Integer.parseInt(string), mapVals);
                }
            }

            ArrayList<Integer> mapVals = map.get(Integer.parseInt(list.getFirst()));
            ArrayList<Integer> listInt = new ArrayList<>(list.stream().map((Integer::parseInt)).toList());

            listInt.removeAll(List.of(Integer.parseInt(list.getFirst())));
            listInt.removeAll(mapVals);
            listInt.addAll(mapVals);

            map.put(Integer.parseInt(list.getFirst()),listInt);

        }
        return map;
    }

}
