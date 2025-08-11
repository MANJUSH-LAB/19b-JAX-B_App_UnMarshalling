package com.mkorg.bindings;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import lombok.Data;

@Data
@XmlRootElement(name = "student") // Add to work with JAX-B api -oneTime operation-1
@XmlAccessorType(XmlAccessType.FIELD)
public class Student {
	@XmlElement(name = "student-id") // to customise element name
	private Integer id;
	@XmlElement(name = "student-name")
	private String name;

	
	 @XmlAttribute // to represent variable as parent tag else it consider as chield tag
	 private String standard;
	 

	@XmlElement(name = "student-rank")
	private Integer rank;

//2-convert Java to XML format-Marshlling

}
