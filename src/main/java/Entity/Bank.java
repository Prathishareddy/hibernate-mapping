package Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Bank {
	@Id
	private int id;
	private String name;
	@OneToMany(cascade=CascadeType.ALL)
	private List<Accounts>account;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Accounts> getAccount() {
		return account;
	}
	public void setAccount(List<Accounts> account) {
		this.account = account;
	}
	
	
	
	

}
