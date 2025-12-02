package org.example;

import java.io.*;

public class Main {
    public static void main(String[] args) {

        String inputFileName = "studentsEN.txt";
        String outputFileName = "students_with_5.txt";

        System.out.println("--- Starting File Processing ---");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFileName));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\s+");

                if (data.length >= 3) {
                    String surname = data[0];
                    String name = data[1];
                    String score = data[2];

                    if (score.equals("5")) {
                        System.out.println("Found top student: " + surname + " " + name);

                        writer.write(surname + " " + name + " " + score);
                        writer.newLine();
                    }
                }
            }
            System.out.println("--- Done! Check " + outputFileName + " ---");

        } catch (FileNotFoundException e) {
            System.out.println("criticall error: File '" + inputFileName + "' not found.");
            System.out.println("Please create this file in your project folder (next to src or inside root).");
        } catch (IOException e) {
            System.out.println("(!) I/O Error: " + e.getMessage());
        }
    }
}