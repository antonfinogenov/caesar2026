package core;

public class MessagesSource {

    public static final String GREETINGS = "Привет! Здесь ты можешь закодировать и раскодировать любой текст, " +
            "написанный кириллицей из файла. Если в тексте будут другие символы - они будут пропущены. ";
    public static final String MENU_HEADER =  "Пожалуйста, введи номер нужного тебе действия: ";
    public static final String MENU = " 1. Закодировать текстовый файл шифром Цезаря \n " +
            "2. Раскодировать текстовый файл, закодированный шифром Цезаря, зная ключ \n " +
            "3. Раскодировать текстовый файл, закодированный шифром Цезаря без ключа ";
    public static final String WRONG_NUMBER = "Ты ввел неверный номер. Введи что-то из списка";
    public static final String SOURCE_REQUEST = "Введи адрес текстового файла";
    public static final String PATH_REQUEST = "Куда записать результат? Дай адрес";
    public static final String KEY_REQUEST = "Введи корректный ключ. Это любое целое число от 1.";
    public static final String SUCCESS = "Готово.";
    public static final String STUB = "Я пока что не доделал функционал. Давай что-нибудь другое попробуем.";
    public static final String PATH_INVALID = "Что-то не так с адресом файла. Пришли существующий адрес";
    public static final String KEY_INVALID = "Ключ должен быть числом, начиная от 1. Введи корректное число";
}
