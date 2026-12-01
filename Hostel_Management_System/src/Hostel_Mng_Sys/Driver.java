package Hostel_Mng_Sys;

public class Driver {

	public static void main(String[] args) {

	        try {

	            
	            HostelStudent s1 = new HostelStudent( 101,  " Rahul Sharma ", 9876543210L, "Engineering",4,"YES", "AC", 205,6 );

	            
	            HostelStudent s2 = new HostelStudent( 102, "Ananya Rao", 9988776655L, "MBA",2 ,"YES", "Shared",108,5 );

	            
	            System.out.println("STUDENT 1 DETAILS ");
	            System.out.println(s1);

	            System.out.println("STUDENT 2 DETAILS ");
	            System.out.println(s2);

	            
	            System.out.println(" STRING OPERATIONS ");

	            String course = s1.getCourseName();

	            System.out.println("Course Length : " + course.length());

	            System.out.println("Upper Case Room Type : "
	                    + "ac".toUpperCase());

	            System.out.println("Contains Engineering : "
	                    + course.contains("Engineering"));

	            System.out.println("Substring Example : "
	                    + "BLOCK-A205".substring(0, 7));

	            System.out.println("equalsIgnoreCase Example : "
	                    + "yes".equalsIgnoreCase(
	                    s1.getHostelRequired()));

	           
	            System.out.println("\n===== STUDENT COMPARISON =====");

	            if (s1.equals(s2)) {
	                System.out.println("Both students are same");
	            } else {
	                System.out.println("Students are different");
	            }

	            
	            HostelStudent s3 = new HostelStudent(1, "ME",999999999L,"Degree",1,"YES","Luxury",-1, 4);

	            System.out.println(s3);

	        }

	        catch (NumberFormatException e) {

	            System.out.println("Invalid numeric input");

	        }

	        catch (NullPointerException e) {

	            System.out.println("Null value found");

	        }

	        catch (InvalidRoomException e) {

	            System.out.println(e.getMessage());

	        }

	        finally {

	            System.out.println("Program executed successfully");
	        }
	    
	

	}

}
