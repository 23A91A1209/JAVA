package IOoperations;

import java.io.*;

public class sourcedestination {

    public static void main(String[] args){
        File f = new File("employee.txt");
        File f2 = new File("destination.txt");
        try{
            BufferedReader br = new BufferedReader(new FileReader(f));
            BufferedWriter writer = new BufferedWriter(new FileWriter(f2));
            String line;
            while((line = br.readLine())!=null){
                writer.write(line);
                writer.newLine();
            }
            writer.close();
            br.close();
            System.out.println("File copied successfully");
        }
        catch(IOException e){
            System.out.println("Error copying file: "+e.getMessage());
        }
    }
}
