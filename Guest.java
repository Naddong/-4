
public class Guest extends Person{

	private String email;
	
	public Guest() 
	{
        super(); 
        this.email = "";
    }
	public Guest(String name, int id, String phone, String email) 
	{
        super(name, id, phone); 
        setEmail(email);
    }
	
	public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }



}
