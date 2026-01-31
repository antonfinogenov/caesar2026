package core;

import model.ProcessingResult;
import service.FileService;
import service.ValidationService;

import java.util.Scanner;

public class CaesarApp {

    private final Scanner scanner = new Scanner(System.in);
    CaesarCoder caesarCoder = new CaesarCoder();

    public static void main(String[] args) throws Exception {
        // todo: создать экземпляр приложения и запустить

        CaesarApp caesarApp = new CaesarApp();
        caesarApp.printWelcomeMessage();
        caesarApp.run();
    }

    public void run() throws Exception {

        int actionNumber = showMainMenu();

        switch (actionNumber) {
            case 1:
                processEncodeFile();
                break;
            case 2:
                processDecodeFile();
                break;
            case 3:
                brutForceChosen();
                break;
            default:
                displayError(MessagesSource.WRONG_NUMBER);
                run();

        }

    }

    private void printWelcomeMessage() {
        System.out.println(MessagesSource.GREETINGS);
    }

    private int showMainMenu() {
        System.out.println(MessagesSource.MENU_HEADER);
        System.out.println(MessagesSource.MENU);
        String answer = scanner.nextLine();
        int result = 0;
        if (ValidationService.isInt(answer)) {
            result = Integer.parseInt(answer);
        }
        return result;
    }

    private void processEncodeFile() throws Exception {

        String inputPath = getInputFilePath();
        String outputPath = getOutputFilePath();
        int key = requestKey();

        FileService fileService = new FileService();
        char[] text = fileService.readFile(inputPath);
        ValidationService.validateText(text);
        ProcessingResult processingResult = caesarCoder.encodeText(text, key);
        System.out.println("Шифруем файл " + processingResult.getInputPreview());
        fileService.writeFile(text, outputPath);
        System.out.println(processingResult.getMessage());
        System.out.println("Файл зашифрован " + processingResult.getOutputPreview());

    }


    private void processDecodeFile() throws Exception {

        String inputPath = getInputFilePath();
        String outputPath = getOutputFilePath();
        int key = requestKey();

        FileService fileService = new FileService();
        char[] text = fileService.readFile(inputPath);
        ValidationService.validateText(text);

        ProcessingResult processingResult = caesarCoder.decodeText(text, key);
        System.out.println("Расшифровываем файл " + processingResult.getInputPreview());
        fileService.writeFile(text, outputPath);
        System.out.println(processingResult.getMessage());
        System.out.println("Файл расшифрован " + processingResult.getOutputPreview());

    }

    private String getInputFilePath() {
        System.out.println(MessagesSource.SOURCE_REQUEST);
        String pathStr = scanner.nextLine();
        while (!ValidationService.pathIsValid(pathStr)) {
            System.out.println(MessagesSource.PATH_INVALID);
            pathStr = scanner.nextLine();
        }
        return pathStr;
    }

    private String getOutputFilePath() {
        System.out.println(MessagesSource.PATH_REQUEST);
        String outputPath = scanner.nextLine();
        while (!ValidationService.isValidPathSyntax(outputPath)) {
            displayError(MessagesSource.PATH_INVALID);
            outputPath = scanner.nextLine();
        }
        return outputPath;
    }

    private void displayError(String message) {
        System.out.println(message);
    }

    private int requestKey() {
        System.out.println(MessagesSource.KEY_REQUEST);
        String keyString = scanner.nextLine();
        while (!ValidationService.isInt(keyString)) {
            displayError(MessagesSource.KEY_INVALID);
            keyString = scanner.nextLine();
        }
        return Integer.parseInt(keyString);

    }

    private void brutForceChosen() throws Exception {
        System.out.println(MessagesSource.STUB);
        run();
    }


}
