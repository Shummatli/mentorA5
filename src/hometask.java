import java.io.*;
import java.util.Scanner;

public class hometask{
    private static final String filename = "tasks.txt";

    public static void main(String[] args) {
        System.out.println("Tapşırıq daxil etməyə başlayın. Çıxmaq üçün 'exit' yazın.");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true));
             Scanner scanner = new Scanner(System.in)) {

            String task;


            while (true) {
                System.out.print("Tapşırıq daxil edin: ");
                task = scanner.nextLine();

                if (task.equalsIgnoreCase("exit")) {
                    break;
                }

                writer.write(task);
                writer.newLine();
            }




        } catch (IOException e) {
            System.err.println("Fayla yazarkən xəta baş verdi: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n--- Bütün Tapşırıqlar ---");
        readAndPrintTasks();
    }

    private static void readAndPrintTasks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }


        } catch (IOException e) {
            System.err.println("Fayldan oxuyarkən xəta baş verdi: " + e.getMessage());
        }
    }
}
