// MadLibs.java
// Requirements:
// 1. Use at least 3 string variables


public class MadLibs {
    public static void main(String[] args) {
        // "User input" stored as variables
        //String name = "Raghav";
        //String animal = "penguin";
        //String place = "park";

        // Build the story
        String story = args[0] + " went to " + args[1] + " and saw a " + args[2] + " dancing on a table!";

        // Print the story
        System.out.println(story);
    }
}
