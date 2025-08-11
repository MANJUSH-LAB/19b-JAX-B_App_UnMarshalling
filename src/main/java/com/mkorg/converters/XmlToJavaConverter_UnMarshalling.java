package com.mkorg.converters;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import com.mkorg.bindings.Student;

public class XmlToJavaConverter_UnMarshalling {

	public static void main(String[] args)throws Exception {
		

	File xmlFile = new File("student.xml");
	
	JAXBContext jaxbContext = JAXBContext.newInstance(Student.class);
	Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
	Student student = (Student) unmarshaller.unmarshal(xmlFile);
	System.out.println(student);
	
	}
	
}
