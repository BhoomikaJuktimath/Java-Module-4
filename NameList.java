import java.util.*;

public class NameList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Asha");
        list.add("Riya");
        list.add("John");
        list.add("Meera");
        list.add("Karan");

        list.remove("John"); 

        System.out.println(list); 
}
