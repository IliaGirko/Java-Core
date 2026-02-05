package pro.sky.javacalculator;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CalcServiceImpliments implements CalcService {
    public String calculatorFirstPage() {
        return "<h1>Добро пожаловать в калькулятор</h1>";
    }

    public int[] checkingParameters(Map<String, String> params) {
        if (params.size() == 2 && params.containsKey("num1") && params.containsKey("num2")) {
            try {
                int n1 = Integer.parseInt(params.get("num1"));
                int n2 = Integer.parseInt(params.get("num2"));
                return new int[] {n1, n2};
            } catch (NumberFormatException e) {
                return new int[1];
            }
        } else {
            return new int[1];
        }
    }

    public String plus(int num1, int num2) {
        return "<h1>" + num1 + " + " + num2 + " = " + (num1 + num2) + "</h1>";
    }

    public String minus(int num1, int num2) {
        return "<h1>" + num1 + " - " + num2 + " = " + (num1 - num2) + "</h1>";
    }

    public String multiply(int num1, int num2) {
        return "<h1>" + num1 + " * " + num2 + " = " + (num1 * num2) + "</h1>";
    }

    public String divide(int num1, int num2) {
        return "<h1>" + num1 + " / " + num2 + " = " + (num1 / num2) + "</h1>";
    }

    public String errorMessage(String nameMethod) {
        if (!nameMethod.equals("divide")) {
            return "<h1>Необходимо в запросе передать два аргумента целочисленного типа: num1 и num2, пример:</h1>" +
                    "<h2>localhost:8080/calculator/" + nameMethod + "?num1=5&num2=5</h2>";
        } else {
            return "<h1>Необходимо в запросе передать два аргумента целочисленного типа: num1 и num2, пример:</h1>" +
                    "<h2>localhost:8080/calculator/" + nameMethod + "?num1=5&num2=5</h2>" +
                    "<p></p>" +
                    "<h1>А так же учтите что делить на ноль нельзя))</h1>";
        }
    }
}
