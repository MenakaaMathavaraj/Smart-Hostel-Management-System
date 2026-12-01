package Hostel_Mng_Sys;

public class student extends Person  {
	private String courseName;
	private int semester;
	private String  hostelRequired;
	
	public student() {
		this(0,"Not defined", 0000000000L,"choose_Degree",1,"NO");
	}
	public student(int personId, String personName, long phoneNumber,String courseName,
            int semester,
            String hostelRequired) {
		
		super(personId ,personName.trim(), phoneNumber);
		
		this .courseName = courseName;
		this.semester = semester;
		this.hostelRequired = hostelRequired;
	}
	 public double calculateMessFee() {

	        if (courseName.equalsIgnoreCase("Engineering")) {
	            return 3500;
	        } else if (courseName.equalsIgnoreCase("MBA")) {
	            return 3000;
	        } else {
	            return 2500;
	        }
	    }
	public String getCourseName() {
		return courseName;
	}
	public void setcourseName( String courseName) {
		this .courseName = courseName;
	}
	public int getSemester() {
		return semester;
	}
	public void setsemester(int semester) {
		this.semester = semester;
	}
	public String getHostelRequired() {
		return hostelRequired;
	}
	public void sethostelRequired( String hostelRequired) {
		this.hostelRequired = hostelRequired;
	}
	
	@Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        student s = (student) obj;

        return this.getPersonId() == s.getPersonId()
                && this.courseName.equalsIgnoreCase(s.courseName);
    }
	
	@Override
	public String toString() {
		return "courseName : " + courseName + "semester : " + semester + "hostelRequired : " + hostelRequired;
	}
	
	
	

}
