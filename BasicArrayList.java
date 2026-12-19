import java.util.*;
public class BasicArrayList {
    public static void main(String[] args) {
        List<String> birds = new ArrayList<>();

        birds.add("hawk");
         birds.add("robin");
          birds.add(0,"blue jay");
            System.out.println(birds.size());
            birds.remove(0);
            System.out.println(birds);
            birds.clear();
            System.out.println(birds);
            List<String> birds2 = birds;
             System.out.println(birds);
             birds2.add("hawk");
             System.out.println(birds);
             System.out.println(birds2.isEmpty());
             birds2.clear();
               System.out.println(birds2.isEmpty());
               

    }
}
