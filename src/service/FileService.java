package service;

import exception.CaesarException;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;


public class FileService {

    // Reading all the elements to char array. Cutting empty end.

    public char[] readFile(String filePath) throws Exception {
        Path path = Path.of(filePath);
        if (!Files.exists(path)) {
            return null;
        }
        try (FileReader reader = new FileReader(path.toFile())) {
            long fileSize = path.toFile().length();
            if (fileSize > Integer.MAX_VALUE) {
                throw new Exception("Too large file");
            }

            char[] result = new char[(int) fileSize];
            int i = 0;

            for (; i < result.length; i++) {
                int readChar = reader.read();
                if (readChar == -1) {
                    break;
                }
                result[i] = (char) readChar;
            }
            int end = result.length - 1;
            for (; end >= 0; end--) {
                if (result[end] != '\0' && result[end] != ' ' && result[end] != '\u0000') {
                    break;
                }

            }
            char[] cuttedResult = Arrays.copyOf(result, end + 1);
            return cuttedResult;
        }
    }

    //Writing char array to file

    public void writeFile(char[] text, String filePath) throws CaesarException {
        Path path = Path.of(filePath);
        if (!Files.exists(path)) {
            try {
                createNewFile(filePath);
            } catch (Exception e) {
                throw new CaesarException("Не могу создать такой файл", e);
            }


        }
        try (
                BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(text);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void createNewFile(String filePath) throws CaesarException {
        Path path = Path.of(filePath);
        if (!path.isAbsolute()) {
            path.toAbsolutePath();
        }
        try {
            Files.createDirectories(path.getParent());
            Files.createFile(path);
        } catch (FileSystemException e) {
            throw new CaesarException("Не могу найти эту директорию", e);
        } catch (IOException e) {
            throw new CaesarException("Ошибка при создании файла", e);
        }

    }
}
