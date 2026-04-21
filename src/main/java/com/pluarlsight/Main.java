package com.pluarlsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
        String formatDate = localDateTime.format(formatter);
        String log = "logs.cvs";
        String input = "";

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(log, true));

            writer.write(formatDate + " Launch\n");
            while (!input.equalsIgnoreCase("X")) {
                System.out.print("Enter a search term ( X to exit): ");
                input = scanner.nextLine();
                if (!input.equalsIgnoreCase("X")) {
                    writer.write(formatDate + " search: " + input + "\n");
                }
            }
            writer.write( formatDate + " exit\n");
            writer.close();
            scanner.close();
        } catch(Exception a){
            System.out.println("oh no!");
        }
    }
}
