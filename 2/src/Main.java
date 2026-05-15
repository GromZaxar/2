import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите команду (save/load): ");
        String word = sc.next();

        if (word.equals("save")) {
            try (FileWriter fw = new FileWriter("result.txt")) {
                System.out.print("Введите a: ");
                double a = sc.nextDouble();
                System.out.print("Введите b: ");
                double b = sc.nextDouble();
                System.out.print("Введите c: ");
                double c = sc.nextDouble();

                Discriminant d = new Discriminant(a, b, c);
                String s = d.saveFile();
                fw.write(s);
                System.out.println("Результат сохранен в файл.");
            } catch (IOException e) {
                System.err.println("Ошибка: " + e.getMessage());
            }
        } else if (word.equals("load")) {
            try (FileReader reader = new FileReader("result.txt")) {
                StringBuilder content = new StringBuilder();
                int ch;
                while ((ch = reader.read()) != -1) {
                    content.append((char) ch);
                }
                System.out.println(content);
            } catch (IOException e) {
                System.err.println("Ошибка: " + e.getMessage());
            }
        } else {
            System.err.println("Неизвестная команда.");
        }
    }
}

