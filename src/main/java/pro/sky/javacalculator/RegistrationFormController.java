package pro.sky.javacalculator;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/registration_form")
public class RegistrationFormController {
    private final RegFormService regFormService;

    public RegistrationFormController(RegFormService regFormService) {
        this.regFormService = regFormService;
    }

    @GetMapping()
    public String calculatorPlus(@RequestParam Map<String, String> params) {
        if (regFormService.checkingParameters(params).length == 3) {
            return regFormService.plus(regFormService.checkingParameters(params)[0], regFormService.checkingParameters(params)[1]);
        } else {
            return regFormService.errorMessage("plus");
        }
    }

}