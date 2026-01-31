package core;

import java.util.HashMap;
import java.util.Map;

public class Alphabet {

    public static final Map<Character, Integer> ORIGINAL_ALPHABET;
    public static final Map<Integer, Character> NUMBERED_ALPHABET;
    public static Map<Character, Integer> ShiftedAlphabet = new HashMap<>();
    public static Map<Integer, Character> ShiftedNumberedAlphabet = new HashMap<>();

    static {
        ORIGINAL_ALPHABET = new HashMap<>() {{
            put(' ', 0);

            put('а', 1);
            put('б', 2);
            put('в', 3);
            put('г', 4);
            put('д', 5);
            put('е', 6);
            put('ж', 7);
            put('з', 8);
            put('и', 9);
            put('й', 10);
            put('к', 11);
            put('л', 12);
            put('м', 13);
            put('н', 14);
            put('о', 15);
            put('п', 16);
            put('р', 17);
            put('с', 18);
            put('т', 19);
            put('у', 20);
            put('ф', 21);
            put('х', 22);
            put('ц', 23);
            put('ч', 24);
            put('ш', 25);
            put('щ', 26);
            put('ъ', 27);
            put('ы', 28);
            put('ь', 29);
            put('э', 30);
            put('ю', 31);
            put('я', 32);

            put('.', 33);
            put(',', 34);
            put('”', 35);
            put('’', 36);
            put(':', 37);
            put('-', 38);
            put('!', 39);
            put('?', 40);
        }};
        NUMBERED_ALPHABET = new HashMap<>() {{
            put(0, ' ');

            put(1, 'а');
            put(2, 'б');
            put(3, 'в');
            put(4, 'г');
            put(5, 'д');
            put(6, 'е');
            put(7, 'ж');
            put(8, 'з');
            put(9, 'и');
            put(10, 'й');
            put(11, 'к');
            put(12, 'л');
            put(13, 'м');
            put(14, 'н');
            put(15, 'о');
            put(16, 'п');
            put(17, 'р');
            put(18, 'с');
            put(19, 'т');
            put(20, 'у');
            put(21, 'ф');
            put(22, 'х');
            put(23, 'ц');
            put(24, 'ч');
            put(25, 'ш');
            put(26, 'щ');
            put(27, 'ъ');
            put(28, 'ы');
            put(29, 'ь');
            put(30, 'э');
            put(31, 'ю');
            put(32, 'я');

            put(33, '.');
            put(34, ',');
            put(35, '”');
            put(36, '’');
            put(37, ':');
            put(38, '-');
            put(39, '!');
            put(40, '?');
        }};
    }

    private Alphabet() {
        // todo% запрет создания  - утилитарный класс
    }

    public static void CreateShiftedAlphabet(int key) {
        for (Map.Entry<Character, Integer> entry : ORIGINAL_ALPHABET.entrySet()) {
            int i = (entry.getValue() + key) % ORIGINAL_ALPHABET.size();
            ShiftedAlphabet.put(entry.getKey(), i);
        }
    }

    public static void CreateShiftedNumberedAlphabet(int key) {
        for (Map.Entry<Integer, Character> entry : NUMBERED_ALPHABET.entrySet()) {
            int i = (entry.getKey() + key) % NUMBERED_ALPHABET.size();
            ShiftedNumberedAlphabet.put(i, entry.getValue());
        }

    }
}
