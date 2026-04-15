package com.pluralsight;
import java.util.*;

public class HighscoreApp {
    public static Scanner myScanner = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.print("Please enter a game score: ");

        String userScore = myScanner.nextLine().trim();

        //split the array teams and print to see how they're split
        String[] teams = userScore.split("\\|");
        System.out.println(Arrays.toString(teams));

        //split teams further by names and scores
        String[] names = teams[0].split(":");
        String[] scores = teams[1].split(":");

        //assigned index names to variables to separate team names
        String team1 = names[0];
        String team2 = names[1];

        //converted string values to int values
        int score1 = Integer.parseInt(scores[0]);
        int score2 = Integer.parseInt(scores[1]);



        //compares score 1 with score 2, if score 1 is higher, the winner is name 1 and vice versa
        if (score1 > score2) {
            System.out.println("Winner: " + team1);
        }
        else {
            System.out.println("Winner: " + team2);
        }
    }
}
