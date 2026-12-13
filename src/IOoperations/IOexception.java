package IOoperations;

import java.io.FileReader;
import java.io.IOException;

public class IOexception {

    public static void main(String[] args){
        try {
            FileReader reader = new FileReader("employee.txt");
            int ch;
            while ((ch = reader.read()) != -1) {
                System.out.println((char) ch);
            }
            reader.close();
        }
        catch(IOException e){
            System.out.println("Erro: "+e.getMessage());
        }

    }
}
