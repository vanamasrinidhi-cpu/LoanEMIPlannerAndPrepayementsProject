package com.klu.leps.io;

import com.klu.leps.model.Prepayment;
import com.klu.leps.model.Installment;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class FileIO {

    public static Prepayment[] readPrepaymentsCsv(String path) {
        Prepayment[] arr = new Prepayment[0];
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(path));
            String line = br.readLine(); // header
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 2) continue;
                int month = Integer.parseInt(parts[0].trim());
                double amount = Double.parseDouble(parts[1].trim());
                Prepayment p = new Prepayment(month, amount);
                Prepayment[] tmp = new Prepayment[arr.length + 1];
                for (int i = 0; i < arr.length; i++) tmp[i] = arr[i];
                tmp[arr.length] = p;
                arr = tmp;
            }
        } catch (Exception e) {
            // ignore -> return empty
        } finally {
            try { if (br != null) br.close(); } catch (Exception ex) {}
        }
        return arr;
    }

    public static void writeAmortizationCsv(String path, Installment[] schedule) {
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(path));
            pw.println("month,emi,interest,principal,balance");
            for (int i = 0; i < schedule.length; i++) pw.println(schedule[i].toString());
            pw.flush();
        } catch (Exception e) {
            System.err.println("Failed to write amortization.csv: " + e.getMessage());
        } finally {
            if (pw != null) pw.close();
        }
    }

    public static void writeSavingsTxt(String path, double noPre, double withPre) {
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(path));
            pw.println("Total interest without prepayment: " + String.format("%.2f", noPre));
            pw.println("Total interest with prepayment   : " + String.format("%.2f", withPre));
            pw.println("Interest saved                   : " + String.format("%.2f", (noPre - withPre)));
            pw.flush();
        } catch (Exception e) {
            System.err.println("Failed to write savings.txt: " + e.getMessage());
        } finally {
            if (pw != null) pw.close();
        }
    }
}

