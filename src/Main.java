import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;

public class Main {
    public static void main(String[] args) throws IOException {
        // Задание 1 и 2
        InputStream in = System.in;
        OutputStream out = System.out;
        byte[] message = "Enter message (<= 10 bytes)".getBytes();
        out.write(message);
        out.write('\n');
        out.flush();

        byte[] buf = new byte[10];
        in.read(buf);

        out.write("You entered: ".getBytes());
        out.write(buf);
        out.flush();

        // Задание 3
        /*
         * InputStream и OutputStream работают с байтами (0 - 255) - ASCII
         * А Reader и Writer работают с Unicode.
         * Таким образом они позволяют корректно работать с файлами, например в кодироке UTF-8, где один символ может занимать несколько байт
         */

        // Задание 4
        // AutoClosable позволяем объектам использовать в конструкции try-with-resources
        // То есть при входе в try выделяются ресурсы (память), а сам интерфейс позволяется автоматический вызов close при выходе из try

        try(BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))){
            // BufferedReader - реализует AutoClosable
            System.out.print("Введите строку: ");
            String line = reader.readLine();
            System.out.println("Вы ввели: " + line);
        } catch (IOException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        }
    }
}
