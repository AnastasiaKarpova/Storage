import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Main{
    public static void main(String[] args) {
        Storage<String> stringStorage = new Storage<>();
        stringStorage.add("Milk");
        stringStorage.add("IceCream");
        stringStorage.add("Chocolate");
        stringStorage.removed("Chocolate");

        System.out.println(stringStorage.statistics());
        System.out.println(stringStorage.history);
    }
}
