
public class Person {
	
	//기본정보 : 이름, 아이디, 전화번호
	private String name;
	private int id;
	private String phone_number;
	
	public Person()	
	{
		name = "";
		id = 0;
		phone_number = "";
	}
	public Person(String name, int id, String phone_number)
	{
		setName(name);
		this.id=id;
		setPhone(phone_number);
	}
	
	public void setName(String n)
	{
		name = n;
	}

	public void setPhone(String p)
	{
		phone_number = p;
	}

	public String getName()
	{
		return name;
	}
	public int getID()
	{
		return id;
	}
	public String getPhone()
	{
		return phone_number;
	}
}
