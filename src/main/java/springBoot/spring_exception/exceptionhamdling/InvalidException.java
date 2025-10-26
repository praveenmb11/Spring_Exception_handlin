package springBoot.spring_exception.exceptionhamdling;

public class InvalidException extends RuntimeException {

	public InvalidException(String message) {
      super(message);
	}

}
