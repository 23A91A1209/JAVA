package IOoperations;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class randw {
    public static void main(String[] args) throws IOException {
        File file = new File("employee.txt");
        if(file.createNewFile()){
            System.out.println("File created successfully");
        }
        else{
            System.out.println("File already exists");
        }

        FileWriter writer = new FileWriter("employee.txt");
        writer.write("Name: Mounika\n");
        writer.write("Age:20\n");
        writer.close();
        System.out.println("Data written successfully");



    }
}
