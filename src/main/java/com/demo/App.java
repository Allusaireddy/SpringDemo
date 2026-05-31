package com.demo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class App 
{
    public static void main( String[] args )
    {
 //tightly coupled relation, object explicitly created 
    	//Employee emp= new Employee();
    	//emp.display();
    	
    	//by using spring container we can access object
    	
  //1.bean factory is a basic container
    	
//    BeanFactory factory= 
//    		new XmlBeanFactory(new ClassPathResource("springConfig.xml"));
//    	
//    	Employee emp=(Employee)factory.getBean("keerthi");
//    	
//    	emp.display();
//    	System.out.println(emp);//by using tostring
 
    	
//2.application context
    	ApplicationContext context=
    			new ClassPathXmlApplicationContext("springConfig.xml");
    	Employee emp=(Employee)context.getBean("keerthi");
    	System.out.println(emp);
    }
}
