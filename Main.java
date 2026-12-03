import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int listSize = random.nextInt(6) + 15;

        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < listSize; i++) {
            int randomNumber = random.nextInt(79) + 10;
            numbers.add(randomNumber);
        }
        System.out.println("list size: " + numbers.size());

        int evenCount = 0;
        int oddCount = 0;
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("luwi ricxvebi: " + evenCount);
        System.out.println("kenti ricxvebi:" + oddCount);

        numbers.remove(numbers.size() - 4);
        numbers.remove(numbers.size() - 3);

        numbers.clear();

    }
}
