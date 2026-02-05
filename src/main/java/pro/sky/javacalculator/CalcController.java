package pro.sky.javacalculator;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/calculator")
public class CalcController {
    private final CalcService calcService;

    public CalcController(CalcService calcService) {
        this.calcService = calcService;
    }

    @GetMapping()
    public String calculatorFirstPage() {
        return calcService.calculatorFirstPage();
    }

    @GetMapping(path = "/plus")
    public String calculatorPlus(@RequestParam Map<String, String> params) {
        if (calcService.checkingParameters(params).length == 2) {
            return calcService.plus(calcService.checkingParameters(params)[0], calcService.checkingParameters(params)[1]);
        } else {
            return calcService.errorMessage("plus");
        }
    }

    @GetMapping(path = "/minus")
    public String calculatorMinus(@RequestParam Map<String, String> params) {
        if (calcService.checkingParameters(params).length == 2) {
            return calcService.minus(calcService.checkingParameters(params)[0], calcService.checkingParameters(params)[1]);
        } else {
            return calcService.errorMessage("minus");
        }
    }

    @GetMapping(path = "/multiply")
    public String calculatorMultiply(@RequestParam Map<String, String> params) {
        if (calcService.checkingParameters(params).length == 2) {
            return calcService.multiply(calcService.checkingParameters(params)[0], calcService.checkingParameters(params)[1]);
        } else {
            return calcService.errorMessage("multiply");
        }
    }

    @GetMapping(path = "/divide")
    public String calculatorDivide(@RequestParam Map<String, String> params) {
        if (calcService.checkingParameters(params).length == 2 && calcService.checkingParameters(params)[1] != 0) {
            return calcService.divide(calcService.checkingParameters(params)[0], calcService.checkingParameters(params)[1]);
        } else {
            return calcService.errorMessage("divide");
        }
    }

}
