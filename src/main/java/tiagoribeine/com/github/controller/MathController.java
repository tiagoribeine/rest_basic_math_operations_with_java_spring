package tiagoribeine.com.github.controller;

import org.springframework.web.bind.annotation.*;
import tiagoribeine.com.github.exception.UnsupportedMathOperationException;
import tiagoribeine.com.github.model.MathModel;
import tiagoribeine.com.github.NumberConverter;

@RestController
@RequestMapping("math")
public class MathController {

    @GetMapping("/sum/{numberOne}/{numberTwo}")
    public MathModel sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if (!NumberConverter.IsNumeric(numberOne) || !NumberConverter.IsNumeric(numberTwo)){
            throw new UnsupportedMathOperationException("Please set a numeric value");
        }
        MathModel mathmodel = new MathModel();
        mathmodel.setOperation("Sum");
        mathmodel.setNumberOne(NumberConverter.convertToDouble(numberOne));
        mathmodel.setNumberTwo(NumberConverter.convertToDouble(numberTwo));
        mathmodel.setResult(mathmodel.getNumberOne() + mathmodel.getNumberTwo());
        return mathmodel;
    }

    @GetMapping("/subtraction/{numberOne}/{numberTwo}")
    public MathModel subtraction(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){ if (!NumberConverter.IsNumeric(numberOne) || !NumberConverter.IsNumeric(numberTwo)){
        throw new UnsupportedMathOperationException("Please set a numeric value");
    }
        MathModel mathmodel = new MathModel();
        mathmodel.setOperation("Subtraction");
        mathmodel.setNumberOne(NumberConverter.convertToDouble(numberOne));
        mathmodel.setNumberTwo(NumberConverter.convertToDouble(numberTwo));
        mathmodel.setResult(mathmodel.getNumberOne() - mathmodel.getNumberTwo());
        return mathmodel;
    }

    @GetMapping("/multiplication/{numberOne}/{numberTwo}")
    public MathModel multiplication(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){ if (!NumberConverter.IsNumeric(numberOne) || !NumberConverter.IsNumeric(numberTwo)){
        throw new UnsupportedMathOperationException("Please set a numeric value");
    }
        MathModel mathModel = new MathModel();
        mathModel.setOperation("Multiplication");
        mathModel.setNumberOne(NumberConverter.convertToDouble(numberOne));
        mathModel.setNumberTwo(NumberConverter.convertToDouble(numberTwo));
        mathModel.setResult(mathModel.getNumberOne()* mathModel.getNumberTwo());
        return mathModel;
    }

    @GetMapping("/division/{numberOne}/{numberTwo}")
    public MathModel division(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) {
        if(!NumberConverter.IsNumeric(numberOne) || !NumberConverter.IsNumeric(numberTwo)){
            throw new UnsupportedMathOperationException("Please set a numeric value");
        }
        if(NumberConverter.convertToDouble(numberTwo) == 0){
            throw new UnsupportedMathOperationException("Number can't be 0");
        }
        MathModel mathmodel = new MathModel();
        mathmodel.setOperation("Division");
        mathmodel.setNumberOne(NumberConverter.convertToDouble(numberOne));
        mathmodel.setNumberTwo(NumberConverter.convertToDouble(numberTwo));
        mathmodel.setResult(mathmodel.getNumberOne()/ mathmodel.getNumberTwo());
        return mathmodel;
    }

    @GetMapping("/power/{numberOne}/{numberTwo}")
    public MathModel power(
        @PathVariable("numberOne") String numberOne,
        @PathVariable("numberTwo") String numberTwo
    ){
        if(!NumberConverter.IsNumeric(numberOne) || !NumberConverter.IsNumeric(numberTwo)){
            throw new UnsupportedMathOperationException("Please set a numeric value");
        }
        MathModel mathModel = new MathModel();
        mathModel.setOperation("Power");
        mathModel.setNumberOne(NumberConverter.convertToDouble(numberOne));
        mathModel.setNumberTwo(NumberConverter.convertToDouble(numberTwo));
        mathModel.setResult(Math.pow(mathModel.getNumberOne(), mathModel.getNumberTwo()));
        return mathModel;
    }

    @GetMapping("/sqrt/{number}")
    public MathModel sqrt(
            @PathVariable("number") String number
    )
    {
        if (!NumberConverter.IsNumeric(number)){
            throw new UnsupportedMathOperationException("Please set a numeric value");
        }
        if(NumberConverter.convertToDouble(number) < 0){
            throw new UnsupportedMathOperationException("The number must be > 0");
        }
        MathModel mathmodel = new MathModel();
        mathmodel.setOperation("Square root");
        mathmodel.setNumberOne(NumberConverter.convertToDouble(number));
        mathmodel.setNumberTwo(null);
        mathmodel.setResult(Math.sqrt(mathmodel.getNumberOne()));
        return mathmodel;
    }

    @GetMapping("/percentage/{numberOne}/{numberTwo}")
    public MathModel percentage(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if (!NumberConverter.IsNumeric(numberOne) || !NumberConverter.IsNumeric(numberTwo)){
            throw new UnsupportedMathOperationException("Please set a numeric value");
        }
        MathModel mathModel = new MathModel();
        mathModel.setOperation("Percentage");
        mathModel.setNumberOne(NumberConverter.convertToDouble(numberOne));
        mathModel.setNumberTwo(NumberConverter.convertToDouble(numberTwo));
        mathModel.setResult(mathModel.getNumberOne()*(mathModel.getNumberTwo()/100));
        return mathModel;
    }


}
