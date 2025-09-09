package in.abhayit.util;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import in.abhayit.binding.Person;

public class Unmarshal {

	public static void main(String[] args) throws JAXBException {
		
		JAXBContext context = JAXBContext.newInstance(Person.class);
		Unmarshaller unmarshaller = context.createUnmarshaller();
		Person p = (Person) unmarshaller.unmarshal(new File("Person.xml"));
		System.out.println(p);
	}
}
