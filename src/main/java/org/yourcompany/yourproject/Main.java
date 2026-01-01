package org.yourcompany.yourproject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama file sumber (contoh: data.txt): ");
        String fileName = scanner.nextLine();

        System.out.print("Masukkan jumlah baris per bagian: ");
        int linesPerPart = scanner.nextInt();

        // Queue untuk menampung baris-baris dari file
        Queue<String> lineQueue = new LinkedList<>();

        // 1. Membaca file dan memasukkan ke dalam Queue
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineQueue.add(line); // Enqueue
            }
        } catch (IOException e) {
            System.out.println("Error saat membaca file: " + e.getMessage());
            return;
        }

        // 2. Memproses Queue dan memotong file
        int partNumber = 1;
        while (!lineQueue.isEmpty()) {
            String outputFileName = "part_" + partNumber + ".txt";
            
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {
                // Mengambil data dari Queue sebanyak jumlah baris per bagian
                for (int i = 0; i < linesPerPart && !lineQueue.isEmpty(); i++) {
                    String currentLine = lineQueue.poll(); // Dequeue
                    writer.write(currentLine);
                    writer.newLine();
                }
                System.out.println("Berhasil membuat: " + outputFileName);
                partNumber++;
            } catch (IOException e) {
                System.out.println("Error saat menulis file: " + e.getMessage());
            }
        }

        System.out.println("\nProses pemotongan selesai.");
        scanner.close();
    }
}