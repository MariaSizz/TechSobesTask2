import java.util.ArrayList;
import java.util.List;

public class Main {

    public static List<Integer> metod(int[] massive) {
        final ArrayList<Integer> objects = new ArrayList<>();
        for (int i : massive) {
            if (i % 2 == 0) {
                i++;
            }
            objects.add(i);
        }
        return objects.subList(3, 7);
    }

    public static void main(String[] args) {
        int[] input = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        List<Integer> result = metod(input);
        System.out.println("result после метода: " + result);
    }
}