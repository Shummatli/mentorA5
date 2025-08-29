import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        String desktopPath = "C:/Users/F16/IdeaProjects/mentorA5";

        File folder = new File(desktopPath, "myFolder");
        if (folder.mkdir()) {
            System.out.println("Qovluq yaradıldı: " + folder.getAbsolutePath());
        } else {
            System.out.println("Qovluq artıq mövcuddur.");
        }


        try {
            File file = new File(folder, "task2.txt");
            if (file.createNewFile()) {
                System.out.println("Fayl yaradıldı: " + file.getName());
            } else {
                System.out.println("Fayl artıq mövcuddur.");
            }
            String data = "Salam, dünya!";
            try (FileOutputStream fos = new FileOutputStream(file)) {
                fos.write(data.getBytes()); // String → byte[]
                System.out.println("Məlumat yazıldı.");

            } catch (IOException e) {
                e.printStackTrace();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        File file2 = new File(folder, "taskbuffer.txt");
        if (file2.createNewFile()) {
            System.out.println("Fayl yaradıldı: " + file2.getName());
        } else {
            System.out.println("Fayl artıq mövcuddur.");
        }
        try (BufferedWriter fw = new BufferedWriter(new FileWriter(file2))) {
            fw.write("Salam Im Senan \n");
            fw.newLine();
            fw.write("I am learning java!!\n");
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file2))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }


        }

    }
}
