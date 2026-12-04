package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    public static void saveReceipt(Order order) {
        String fileName = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        new File("receipts").mkdirs();
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("receipts/" + fileName + ".txt"));
            writer.write(order.getOrderDetails());
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving receipt: " + e.getMessage());

        }
    }
}
