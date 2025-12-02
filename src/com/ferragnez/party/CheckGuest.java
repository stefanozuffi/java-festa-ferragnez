package com.ferragnez.party;

import java.util.Scanner;

public class CheckGuest {
    
    public static void main() {
        String[] guestList = {
            "Dua Lipa",
            "Paris Hilton", 
            "Manuel Agnelli", 
            "J-Ax", 
            "Francesco Totti", 
            "Ilary Blasi", 
            "Bebe Vio", 
            "Luis", 
            "Pardis Zarei", 
            "Martina Maccherone", 
            "Rachel Zeilic"
        };

        
        Scanner input = new Scanner(System.in);
        System.out.println("What is your full name?");

        
        String userName = input.nextLine();
        input.close();

        //Formatting of user input
        String userNameF = userName.toLowerCase().trim();

        //Checking if user is in guestList
        boolean isGuest = false;
        for (int i=0; i<guestList.length; i++) {
            String guestNameF = guestList[i].toLowerCase().trim();

            if (userNameF.equals(guestNameF)) {
                isGuest = true;
                break;
            }
        }

        if (isGuest) {
            System.out.println("Of course " + userName + ": you are welcome!");
        } else {
            System.out.println("Nothing, " + userName + ": go away!");
        }

    };
};