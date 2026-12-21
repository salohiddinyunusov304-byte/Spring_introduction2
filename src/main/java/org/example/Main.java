package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/// Eager - Contect yuklanganda bean avto yaratilib qoladi
/// Lazy - Contexdsn beanni chqirsak Bean yaratadi
public class Main {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ioc-settings.xml");

        Person person1 = context.getBean(Person.class);
        Person person2 = context.getBean(Person.class);

        System.out.println(person1);
        System.out.println(person2);

        System.out.println("-------------------------");

        person1.setFullName("Ali Aliyev");
        person1.setAge(18);

        System.out.println(person1);
        System.out.println(person2);

//        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyAutoConfig.class);
//
//        Person person1 = context.getBean(Person.class);
//        Person person2 = context.getBean(Person.class);
//        Person person3 = context.getBean(Person.class);
//
//        System.out.println(System.identityHashCode(person1));
//        System.out.println(System.identityHashCode(person2));
//        System.out.println(System.identityHashCode(person3));

        context.close();
    }
}