package IOoperations;

import java.io.File;
import java.io.IOException;

public class Filepermission {

    public static void main(String[]  args) throws IOException {
        File file = new File("employee.txt");
        System.out.println("Readable: "+file.canRead());
        System.out.println("Witable: "+file.canWrite());
        System.out.println("Executeable: "+file.canExecute());

        //changing file permissions
        //setReadable(true) , setWritable(true), setExecuteable(true), setReadOnly()
    }
}
