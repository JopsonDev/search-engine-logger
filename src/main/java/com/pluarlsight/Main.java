package com.pluarlsight;

import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
        String log = "logs.cvs";
        String input = "";

        try {
            FileWriter writer = new FileWriter(log);

            writer.write(localDateTime + " Launch");
            while (!input.equalsIgnoreCase("X")) {
                System.out.print("Enter a search term ( X to exit): ");
                input = scanner.nextLine();
                writer.write(localDateTime + " " + input + "\n");


            }
            writer.write(localDateTime + " exit");
            writer.close();
            scanner.close();
        } catch(Exception a){
            System.out.println("oh no!");
        }
    }
}
