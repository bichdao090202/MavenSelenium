package railway;

public class Account {
	private String email;
	private String password;
	private String pid;
	
	public Account() {
		super();
	}
	
	public Account(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	}
	
	public Account(String email, String password, String pid) {
		super();
		this.email = email;
		this.password = password;
		this.pid = pid;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	@Override
	public String toString() {
		return "Account [email=" + email + ", password=" + password + ", pid=" + pid + "]";
	}
	
}
