package org.example.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> handleException(EntityNotFoundException ex){
        return new ResponseEntity<>(Result.failureResult("operation.failure","Entity Not found",ex.getMessage()), HttpStatus.BAD_REQUEST);
    }

    public static class Result{
        private String code;
        private String desc;
        private String msg;

        public Result(String  code,String desc,String msg){
            this.code=code;
            this.desc=desc;
            this.msg=msg;
        }

        public static Result failureResult(String  code,String desc,String msg){
            return new Result(code,desc,msg);
        }
    }
}
