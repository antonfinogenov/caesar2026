package service;

import exception.CaesarException;

import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ValidationService {

    public static boolean validateText(char[] text) throws CaesarException {
        // todo: валидация текста для кодирования
        // 2) пройти по всем символам
        // 3) проверить наличие в алфавите
        // 4) выбросить исключение с инфо о позиции ошибки
        if (text == null || text.length == 0) {
            throw new CaesarException("Text is empty");
        }
        return true;
    }

    public static boolean pathIsValid(String pathStr) {
        if (pathStr == null || pathStr.isBlank()) {
            return false;
        }

        try {
            Path path = Paths.get(pathStr);

            return Files.exists(path) && Files.isRegularFile(path);
        } catch (InvalidPathException e) {
            return false;
        }
    }

    public static boolean isValidPathSyntax(String pathStr) {
        if (pathStr == null || pathStr.isBlank()) {
            return false;
        }

        try {
            Path path = Paths.get(pathStr);
            return true;
        } catch (InvalidPathException e) {
            return false;
        }
    }

    public static boolean isInt(String s) {
        if (s == null || s.isBlank()) {
            return false;
        }
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
