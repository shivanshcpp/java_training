package com.coforge;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.beans.Hello;
import com.coforge.beans.item;
import com.coforge.beans.order;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//        ApplicationContext context=new ClassPathXmlApplicationContext("hello-bean.xml");
//        Hello h=(Hello) context.getBean("hello");
//    	h.sayHello();
//    	ApplicationContext context=new ClassPathXmlApplicationContext("item-bean.xml");
//        item i1=(item) context.getBean("item1");
//    	System.out.println(i1);
//    	item i2=(item) context.getBean("i2");
//    	System.out.println(i2);
    	ApplicationContext context=new ClassPathXmlApplicationContext("order-item-bean.xml");
    	order o=(order) context.getBean("ord");
    	System.out.println(o);
    }
}
