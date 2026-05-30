package schoolEntity;
//import org.hibernate.mapping.List;

import java.util.List;

//import org.hibernate.mapping.List;

import Entity.Accounts;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class School {
	@Id
	private int id;
	private String name;
	@OneToMany(cascade=CascadeType.ALL)

	private List<Student>student;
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
	public List<Student> getStudent() {
		return student;
	}
	public void setStudent(List<Student> student) {
		this.student = student;
	}
	

}
