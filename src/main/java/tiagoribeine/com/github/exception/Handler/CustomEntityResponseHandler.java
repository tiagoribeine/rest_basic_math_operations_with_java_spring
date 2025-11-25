package tiagoribeine.com.github.exception.Handler;
import tiagoribeine.com.github.exception.ExceptionResponse;
import tiagoribeine.com.github.exception.UnsupportedMathOperationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

@RestController //Indica que esta classe também é um controller e retorna respostas HTTP (JSON)
@ControllerAdvice //Componente central - Cria um interceptador GLOBAL e permite tratamento global de exceções em todos os controllers do projeto Spring
/*
@ControlerAdvice Deverá ser utilizada sempre que precisamor concentrar algum tratamento que seria espalhado em todos os controllers, assim quando controller lançar uma exceção,
caso ninguém forneça um tratamento mais adequado, ela cairá no tratamento global do controller advice e assim formatará de uma forma mais elegante as exceções.
*/

public class CustomEntityResponseHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<ExceptionResponse> handleAllExceptions(Exception ex, WebRequest request) {
        ExceptionResponse response = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(UnsupportedMathOperationException.class)
    public final ResponseEntity<ExceptionResponse> handleBadRequestExceptions(Exception ex, WebRequest request) {
        ExceptionResponse response = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
