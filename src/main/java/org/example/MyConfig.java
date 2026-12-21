package org.example;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan
@Lazy // java config
public class MyConfig {
//    @Bean
//    @Scope("prototype")
//    public Person person() {
//        return new Person("Salimov Sali", 20);
//    }
}
