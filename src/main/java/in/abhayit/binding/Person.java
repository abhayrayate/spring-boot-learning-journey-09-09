package in.abhayit.binding;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Person {

	private Integer PersonId;
	private String  PersonName;
	private String PersonEmail;
	private Integer PersonMob;
	
	private Address adress;

	public Integer getPersonId() {
		return PersonId;
	}

	public void setPersonId(Integer personId) {
		PersonId = personId;
	}

	public String getPersonName() {
		return PersonName;
	}

	public void setPersonName(String personName) {
		PersonName = personName;
	}

	public String getPersonEmail() {
		return PersonEmail;
	}

	public void setPersonEmail(String personEmail) {
		PersonEmail = personEmail;
	}

	public Integer getPersonMob() {
		return PersonMob;
	}

	public void setPersonMob(Integer personMob) {
		PersonMob = personMob;
	}

	public Address getAdress() {
		return adress;
	}

	public void setAdress(Address adress) {
		this.adress = adress;
	}

	@Override
	public String toString() {
		return "Person [PersonId=" + PersonId + ", PersonName=" + PersonName + ", PersonEmail=" + PersonEmail
				+ ", PersonMob=" + PersonMob + ", adress=" + adress + "]";
	}
	
	
	
	
	
}	
