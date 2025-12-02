package lesson_thread;

import java.io.FileInputStream;
import java.io.IOException;

public class Program2 {
    // чтение файлов
    public static void main(String[] args) throws IOException {
        FileInputStream output = new FileInputStream("src/main/java/lesson_thread/note.html");
        int i;
        while ((i=output.read()) != -1) {
            System.out.print((char) i);
        }
    }
}
