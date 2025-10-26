package springBoot.spring_exception.exceptionhamdling;

public class StudenNotFound extends RuntimeException {

	public StudenNotFound(String message) {
		super(message);
	}

	
}
