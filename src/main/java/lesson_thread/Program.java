package lesson_thread;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Program {
    // запись файлов
    public static void main(String[] args) throws IOException {
        String text = "Hello World";
        // FileOutputStream предназначен для записи байтов в файл
        FileOutputStream output = new FileOutputStream("src/main/java/lesson_thread/note.html");
        byte[] buffer = text.getBytes();
        output.write(buffer,0, buffer.length);
        System.out.println("файл был записан!");
    }
}
