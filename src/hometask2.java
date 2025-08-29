import java.io.*;
import java.util.Scanner;


public class hometask2 {




        private static final String filename = "contacts.csv";

        public static void main(String[] args) {
            addContact();
            System.out.println("\n--- Əlaqələr ---");
            readContacts();
        }

        private static void addContact() {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, true));
                 Scanner scanner = new Scanner(System.in)) {

                System.out.print("Ad daxil edin: ");
                String name = scanner.nextLine();


                System.out.print("Telefon daxil edin: ");
                String phone = scanner.nextLine();



                bw.write(name + "," + phone);
                bw.newLine();

            } catch (IOException e) {


                System.err.println("Fayla yazma zamanı xəta baş verdi: " + e.getMessage());


            }
        }

        private static void readContacts() {
            try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] contact = line.split(",");
                    if (contact.length == 2) {
                        System.out.println("Name: " + contact[0] + ", Phone: " + contact[1]);
                    }
                }
            } catch (FileNotFoundException e) {
                System.err.println("Fayl tapılmadı: " + filename);
            } catch (IOException e) {
                System.err.println("Faylı oxuma zamanı xəta baş verdi: " + e.getMessage());
            }
        }
    }

