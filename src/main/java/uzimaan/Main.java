package uzimaan;


import java.util.ArrayList;

public class Main {
    static void main() {

        ArrayList<String> names = new ArrayList<>();

        names.add("Ali");
        names.add("Vali");
        names.add("Toshmat");
        names.add("Eshmat");
        names.add("Gulchapchap");
        names.add("Sardor");



            if (names.contains("Ali")) {
                names.remove("Ali");
            }

            if (names.contains("Sardor")){
                names.add(1,"Sardor");
            }

        System.out.println("Oxirgi element: " + names.get(names.size() - 1));

        System.out.println("Elementlar soni: " + names.size());

        System.out.println(names);
    }
}