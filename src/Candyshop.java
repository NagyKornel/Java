import java.util.*;

public class Candyshop {
    public static void main(String... args) {

        ArrayList<Object> sweets = new ArrayList<>();
        sweets.add("Cupcake");
        sweets.add(2);
        sweets.add("Brownie");
        sweets.add(false);

        // Accidentally we added "2" and "false" to the sweets list
        // Your task is to change the "2" to "Croissant" and the "false" to "Ice cream"
        // No, don't just edit the lines above! :)
        // Create a method called "repairSweetList()" which takes the list as a parameter
        // and returns a list with the items "2" and "false" replaced (with "Croissant" and "Ice cream")

        // Expected output: [Cupcake, Croissant, Brownie, Ice cream]

        System.out.println(repairSweetList(sweets));
    }
    public static List<Object> repairSweetList(List<Object> l){
        for (int i = 0; i < l.size(); i++){
            if(l.get(i).equals(2)){
                l.set(i, "Croissant");
            }
            if(l.get(i).equals(false)){
                l.set(i, "Ice Cream");
            }
        }
        return l;
    }

    
}