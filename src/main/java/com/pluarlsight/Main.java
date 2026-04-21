package com.pluarlsight;

import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDateTime localDateTime = LocalDateTime.now();
        String log = "logs.cvs";
        String input = "";

        try {
            FileWriter writer = new FileWriter(log);

            while (!input.equalsIgnoreCase("X")) {
                System.out.print("Enter a search term ( X to exit): ");
                input = scanner.nextLine();
                writer.write(LocalDateTime + " " + input);


            }
        } catch(Exception a){
            System.out.println("oh no!");
        }
    }
}
