package Hostel_Mng_Sys;

public class HostelStudent extends student {
	private String roomType;
	private int roomNumber;
	private int numberOfMonths;
	
	 public HostelStudent(int personId, String personName,long phoneNumber,
             String courseName, int semester, String hostelRequired,
             String roomType, int roomNumber, int numberOfMonths)
throws InvalidRoomException {

super(personId, personName, phoneNumber,courseName, semester, hostelRequired);

roomType = roomType.trim().toUpperCase();

if (roomNumber <= 0 ||
    !(roomType.equals("AC")
            || roomType.equals("NON-AC")
            || roomType.equals("SHARED"))) {

throw new InvalidRoomException(
        "Invalid hostel room details entered");
}

this.roomType = roomType;
this.roomNumber = roomNumber;
this.numberOfMonths = numberOfMonths;
}


public double calculateHostelFee() {

double rent = 0;

if (roomType.equalsIgnoreCase("AC")) {
rent = 6000;
} else if (roomType.equalsIgnoreCase("NON-AC")) {
rent = 4000;
} else if (roomType.equalsIgnoreCase("SHARED")) {
rent = 2500;
}

return (rent * numberOfMonths) + calculateMessFee();
}

@Override
public String toString() {

return super.toString()
    + "Room Type : " + roomType + "Room Number : " + roomNumber + "Number Of Months : " + numberOfMonths + "Total Hostel Fee : " + calculateHostelFee();
}


}


