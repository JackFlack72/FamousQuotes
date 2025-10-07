package com.pluralsight;

import java.util.Scanner;
import java.util.*;

public class AliensQuotes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            String[] famousAlienQuotes = {
                    "Game over, man! Game over!",
                    "Get away from her, you b****!",
                    "I say we take off and nuke the entire site from orbit. It's the only way to be sure.",
                    "They mostly come at night. Mostly.",
                    "What the hell are we supposed to use, man? Harsh language?",
                    "I can't lie to you about your chances, but... you have my sympathies.",
                    "Did IQs just drop sharply while I was away?",
                    "Another glorious day in the Corps!",
                    "Stop your grinnin' and drop your linen!",
                    "Hey Vasquez, have you ever been mistaken for a man? No. Have you?"
            };

            System.out.println("Pick a quote (Numbers #1 - #10): ");
            int index = scanner.nextInt();

// changes number from range 1-6 to range 0-5
            index--;

            System.out.println(famousAlienQuotes[index]);

        }catch (Exception exception) {
            System.out.println("The entered number was out of range!");
            exception.printStackTrace();
        }
        scanner.close();

    }
}
