package pro.sky.javacalculator;

import java.util.Map;


public interface RegFormService {
    int[] checkingParameters(Map<String, String> params);

    String plus(int num1, int num2);

    String errorMessage(String nameMethod);

    String[] validCharacters = {
            "q", "Q", "w", "W", "e", "E", "r", "R", "t", "T", "y", "Y", "u", "U", "i", "I", "o", "O", "p", "P",
            "a", "A", "s", "S", "d", "D", "f", "F", "g", "G", "h", "H", "j", "J", "k", "K", "l", "L", "z", "Z",
            "x", "X", "c", "C", "v", "V", "b", "B", "n", "N", "m", "M", "_",
    };
}