import java.io.*;

public class task22 {
    public static void main(String[] args) throws IOException {
        String desktopPath = "C:/Users/F16/Desktop";

        File folder = new File(desktopPath, "Myfolder2");
        if (folder.mkdir()) {
            System.out.println("Qovluq yaradıldı: " + folder.getAbsolutePath());
        } else {
            System.out.println("Qovluq artıq mövcuddur.");
        }
        File file = new File(folder, "lines.txt");
        try {

            if (file.createNewFile()) {
                System.out.println("Fayl yaradıldı: " + file.getName());
            } else {
                System.out.println("Fayl artıq mövcuddur.");
            }
            try (BufferedWriter fw = new BufferedWriter(new FileWriter(file))) {
                fw.write("Salam Im Senan \n");
                fw.newLine();
                fw.write("I am learning java!!\n");
            }
            try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while((line = reader.readLine()) != null){
                    System.out.println(line);
                }
            } catch(IOException e){
                e.printStackTrace();
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}

