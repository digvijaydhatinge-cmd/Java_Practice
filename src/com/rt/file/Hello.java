
package com.rt.file;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Hello {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        // 1. Create folder
        File folder = new File("C:\\CyberSuccess");

        folder.mkdir();

        // 2. Create file
        File f = new File(folder, "info.txt");

        f.createNewFile();

        System.out.println("Folder and file created...");

        // 3. Take input from user
        System.out.println("Enter data: ");
        String str = sc.nextLine();

        // 4. Write data into file
        FileWriter w = new FileWriter(f);

        w.write(str);

        w.close();

        System.out.println("File written...");

        // 5. Read data from file
        FileReader r = new FileReader(f);

        int ch = r.read();

        while (ch != -1) {                      //is start from aski thats why use ch

            System.out.print((char) ch);

            ch = r.read();
        }

        r.close();
        sc.close();
    }
}
