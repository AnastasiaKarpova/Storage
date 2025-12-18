import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

public class Storage <T>{
    ArrayList<T> items = new ArrayList<>();
    LinkedList<String> history = new LinkedList<>();

    void add(T element){
        items.add(element);
        history.add("added: " + element);
    }

    boolean removed(T element){
        boolean removed = items.remove(element);
        if(removed){
            history.add("removed: " + element);
        }
        return removed;
    }

    HashMap<T, Integer> statistics(){
        HashMap<T, Integer> stat = new HashMap<>();
        for(T item: items){
            stat.put(item, stat.getOrDefault(item, 0)+1);

        }
        return stat;
    }

}
