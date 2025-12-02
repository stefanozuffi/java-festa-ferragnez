package com.ferragnez.party;

import java.util.ArrayList;
import java.util.Arrays; 
import java.util.List;
import java.util.Scanner;

//More advanced filtering of guests to still recongize inverted names (e.g. Lipa Dua should enter) 
public class CheckGuestAdv {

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

        System.out.println("What's your name?");
        String userName = input.nextLine();

        input.close();

        //Formatting the userName
        String[] userNameF = format(userName);

        //Looping on Guest List
        boolean isGuest = false;
        int i = 0;
        while (!isGuest && i < guestList.length) {
            String[] guestNameF = format(guestList[i]);

            if (compareArr(userNameF, guestNameF)) {
                isGuest = true;
            }

            i++;
        }

        if (isGuest) {
            System.out.println("Welcome " + userName +'!');
        } else {
            System.out.println("You are not on the list " + userName + "! OUT!");
        }

    }


    public static String[] format(String x) {

        String[] res = Arrays.stream(x.split("\\s+")).map(y -> y.toLowerCase()).toArray(String[]::new);
        return res;
    }


    public static boolean compareArr(String[] arr1, String[] arr2) {

        if (arr1.length != arr2.length) {
            return false;
        }

        List<String> stack = new ArrayList<>();
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                String current = arr2[j];
                if (arr1[i].equals(current) && !stack.stream().anyMatch(x -> x.equals(current))) {
                    stack.add(current);
                    break;
                }
            }
        }

        //Check that the stack comprehends all elements of arr2
        if (stack.size() == arr2.length) {
            return true;
        } else {
            return false;
        }
        
    };
}
