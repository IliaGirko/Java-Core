package pro.sky.javacalculator;

import java.util.Map;

public interface CalcService {
    String calculatorFirstPage();

    int[] checkingParameters(Map<String, String> params);

    String plus(int num1, int num2);

    String minus(int num1, int num2);

    String multiply(int num1, int num2);

    String divide(int num1, int num2);

    String errorMessage(String nameMethod);
}
