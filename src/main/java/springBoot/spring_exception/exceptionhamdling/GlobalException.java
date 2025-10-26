package springBoot.spring_exception.exceptionhamdling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {

	@ExceptionHandler(InvalidException.class)
	public ResponseEntity<String> invalid(InvalidException ie){
		return new ResponseEntity<String>(ie.getMessage(),HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(StudenNotFound.class)
	public ResponseEntity<String> notFound(StudenNotFound nf){
		return new ResponseEntity<String>(nf.getMessage(),HttpStatus.NOT_FOUND);
	} 
}
