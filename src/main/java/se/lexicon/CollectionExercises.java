package se.lexicon;

import java.util.ArrayList;
import java.util.List;

public class CollectionExercises {
    static void main() {
        List<String> daysList = new ArrayList<>();

        daysList.add("Monday");
        daysList.add("Tuesday");
        daysList.add("Wednesday");
        daysList.add("Thursday");
        daysList.add("Friday");
        daysList.add("Saturday");
        daysList.add("Sunday");

        System.out.println(daysList);
        System.out.println("\nDays of the week (formatted):");
        for (int i = 0; i < daysList.size(); i++) {
            System.out.println((i + 1) + ". " + daysList.get(i));
        }


    }
}
