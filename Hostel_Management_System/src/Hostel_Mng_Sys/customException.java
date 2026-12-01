package Hostel_Mng_Sys;

public class customException {
	class InvalidRoomException extends Exception {

	    public InvalidRoomException(String message) {
	        super(message);
	    }
	}

}
