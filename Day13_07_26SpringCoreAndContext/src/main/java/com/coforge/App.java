package com.coforge;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.beans.Company;
import com.coforge.beans.Programmer;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//        ApplicationContext context=new ClassPathXmlApplicationContext("bean.xml");
//        Programmer p=(Programmer) context.getBean("prj");
//        System.out.println(p);
    	  ApplicationContext context=new ClassPathXmlApplicationContext("company-bean.xml");
    	  Company c=(Company) context.getBean("comp");
    	  System.out.println(c);
    	
    }
}
