/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ReceiptService {
    public String generate(String content) throws IOException {
        String dir = AppConfig.getInstance().getReceiptsDir();
        File d = new File(dir);
        if (!d.exists()) d.mkdirs();

        String file = dir + "/receipt-" + System.currentTimeMillis() + ".txt";
        try (FileWriter fw = new FileWriter(file)) {
            fw.write("RECIBO - " + LocalDateTime.now() + "\n\n");
            fw.write(content);
        }
        return file;
    }
}