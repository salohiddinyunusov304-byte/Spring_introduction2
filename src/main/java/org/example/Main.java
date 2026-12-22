package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        /// AOP - Method ichidagi 1-darajali funksionalikni qoldirib, 2-darajali funksionalikni alohida qilib chiqarib
        /// qoyib, method call qilinganda shu 2-darajali methodni oldin yoki keyin avto ishlatib yuborishlilik.

        // Advice - 2-darajali methodni qachon ishlashini belgilaydi

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ioc-settings.xml");
        Performace performace = context.getBean(Performace.class);
        performace.perform();

        context.close();
    }
}