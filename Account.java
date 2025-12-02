
public class Account {

	private String username;
	private String password;
	private boolean logged;
	
	public Account(String username, String userpassword)
	{
		this.username = username;
		this.password = userpassword;
	}
	
	public void login(String username, String password)
	{
		logged = false;
		if(!this.username.equals(username)||!this.password.equals(password))
		{
			throw new AccountException("로그인 실패");
		}
		else 
		{
			logged = true;
		}
		
	}
	
	public boolean logIn()	//로그인의 여부를 확인
	{
		return logged;
	}
}
