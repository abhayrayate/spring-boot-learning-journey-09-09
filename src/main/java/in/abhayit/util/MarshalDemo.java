package in.abhayit.util;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import in.abhayit.binding.Address;
import in.abhayit.binding.Person;

public class MarshalDemo {

	public static void main(String[] args) throws JAXBException {
		
		
		Address a= new Address();
	    a.setAddressId(101);
	    a.setAddressName("Sangavi Tal Sinner");
	    a.setAddressSpot("Radika Aqua");
	    

		Person p = new Person();
		p.setPersonId(01);
		p.setPersonName("Sandip");
		p.setPersonMob(12345678);
		p.setPersonEmail("sanadip@123");
		p.setAdress(a);
		
		
		JAXBContext context = JAXBContext.newInstance(Person.class);
		Marshaller marshaller = context.createMarshaller();
		marshaller.marshal(p, new File("Person.xml"));
		 System.out.println("Done....");
	}
}
