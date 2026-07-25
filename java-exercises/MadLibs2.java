// MadLibs.java
// Requirements:
// 1. Use at least 3 string variables
// args[0] = name (person)
// args[1] = place
// args[2] = animal

public class MadLibs2 {
    public static void main(String[] args) {

        // Store "user input" into variables
        String name = args[0];
        String place = args[1];
        String animal = args[2];

        // Build the story
        String story = name + " went to " + place + " and saw a " + animal + " dancing on a table!";

        // Print the story
        System.out.println(story);
    }
}
