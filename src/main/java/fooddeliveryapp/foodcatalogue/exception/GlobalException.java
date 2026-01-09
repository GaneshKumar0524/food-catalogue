package fooddeliveryapp.foodcatalogue.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalException{

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public RuntimeException exception(RuntimeException ex){
        return ex;
    }
}
