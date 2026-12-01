package Hostel_Mng_Sys;

public abstract class Person {
	private int  personId;
	private String personName;
	private long phoneNumber;
	
	public Person() {
		
	}
	public Person(int personId, String personName,long phoneNumber) {
		this .personId =personId;
		this.personName =personName;
		this.phoneNumber = phoneNumber;
	}
	public int getPersonId() {
		return personId;
	}
	public void setPersonId(int personId) {
		this.personId= personId;
	}
	public String getPersonName() {
		return personName;
	}
	public void setPersonName(String personName) {
		this.personName = personName;
	}
	public int getPhoneNumber() {
		return personId;
	}
	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber= phoneNumber;
	}
	
	@Override
	public String toString() {
		return "personId : " + personId + "personName : " + personName + "phoneNumber : " + phoneNumber;
	}
	
	

}
