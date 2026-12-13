package IOoperations;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Bufferwriter {
    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("employee.txt"));
        bw.write("Name: Bhavana");
        bw.newLine();
        bw.write("Age:20");
        bw.newLine();

        bw.close();
        System.out.println("Fire written successfully");


    }
}
