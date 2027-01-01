package util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    private FileUtil(){}

    public static List<String> leggi(String filePath) {
        List<String> list = new ArrayList<>();
        File file = new File(filePath);
        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            try (BufferedReader bufferedReader = new BufferedReader(
                    new FileReader(file, StandardCharsets.UTF_8))) {

                String riga;
                while ((riga = bufferedReader.readLine()) != null) {
                    list.add(riga);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void scrivi(String filePath, List<String> righe){
        File file = new File(filePath);
        String tmpPath = Config.get("file.tmp");
        File tmp = new File(tmpPath);
        try (PrintWriter printWriter = new PrintWriter(new FileWriter(tmp, StandardCharsets.UTF_8))){
            for (String riga : righe) {
                printWriter.println(riga);
            }
            if (printWriter.checkError()){
                throw new IOException();
            }

            Files.move(tmp.toPath(),file.toPath(),StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);

        }catch (IOException e){
            try {
                Files.deleteIfExists(tmp.toPath());
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            e.printStackTrace();
        }
    }
}
