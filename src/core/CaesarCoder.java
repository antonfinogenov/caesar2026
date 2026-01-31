package core;

import exception.CaesarException;
import model.ProcessingResult;
import service.ValidationService;

public class CaesarCoder {


    public CaesarCoder() {
    }

    public ProcessingResult encodeText(char[] text, int key) throws CaesarException {

        boolean isSuccessful = false;
        isSuccessful = ValidationService.validateText(text);       // Text validation
        String inputPreview = getPreview(text);     // Getting input preview
        Alphabet.CreateShiftedNumberedAlphabet(key);       // Creating shifted alphabet with index as a key
        for (int i = 0; i < text.length; i++) {     // Transforming to lower case
            if (text[i] >= 'А' && text[i] <= 'Я') {
                text[i] = Character.toLowerCase(text[i]);
            }
        }
        for (int i = 0; i < text.length; i++) {     // Encoding text. If the symbol is not from the alphabet it will be skipped
            if (!Alphabet.ORIGINAL_ALPHABET.containsKey(text[i])) {
                continue;
            }
            int index = Alphabet.ORIGINAL_ALPHABET.get(text[i]);
            text[i] = Alphabet.ShiftedNumberedAlphabet.get(index);
        }
        String outputPreview = getPreview(text);
        String message;
        if (isSuccessful) {
            message = "Успешно закодировано";
        } else message = "Не получилось закодировать";

        return new ProcessingResult(isSuccessful, message, inputPreview, outputPreview);
    }

    public ProcessingResult decodeText(char[] text, int key) throws CaesarException {

        boolean isSuccessful = false;
        isSuccessful = ValidationService.validateText(text);       // Text validation
        String inputPreview = getPreview(text);                   // Getting input preview
        Alphabet.CreateShiftedAlphabet(key);       // Creating shifted alphabet with index as a key
        for (int i = 0; i < text.length; i++) {     // Transforming to lower case
            if (text[i] >= 'А' && text[i] <= 'Я') {
                text[i] = Character.toLowerCase(text[i]);
            }
        }
        for (int i = 0; i < text.length; i++) {     // Encoding text. If the symbol is not from the alphabet it will be skipped
            if (!Alphabet.ShiftedAlphabet.containsKey(text[i])) {
                continue;
            }
            int index = Alphabet.ShiftedAlphabet.get(text[i]);
            text[i] = Alphabet.NUMBERED_ALPHABET.get(index);
        }

        String outputPreview = getPreview(text);
        String message;
        if (isSuccessful) {
            message = "Успешно декодировано";
        } else message = "Не получилось декодировать";

        return new ProcessingResult(isSuccessful, message, inputPreview, outputPreview);
    }

    public String getPreview(char[] text) {

        StringBuilder input = new StringBuilder("");
        int previewLength = 20;
        if (text.length < 20) {
            previewLength = text.length;
        }
        for (int i = 0; i < previewLength; i++) {
            input.append(text[i]);
        }
        input.append("...");
        String preview = input.toString();

        return preview;
    }

}
