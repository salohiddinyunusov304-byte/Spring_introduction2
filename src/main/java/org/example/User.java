package org.example;

import lombok.ToString;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import java.util.List;

/// Using spring expression Language
/// # - Qandaysir amaliyot bajarmoqchi bolsak
/// $ - application.propertiesdan malumot oqish uchun
@Component
@ToString
@PropertySource("classpath:application.properties")
public class User {
    @Value("#{'Yunusov'.toUpperCase()}'") // Lombok - immutable class yartish uchun
    private String firstName;

    @Value("#{'Salohiddin'.toUpperCase()}'")
    private String lastName;

    @Value("${user.company}")
    private String company;

    @Value("${user.experience:10}") // default qiymat berish
    private Integer experience;

    @Value("#{{1, 10, 20}}")
    private List<Integer> numbers;

    @Value("#{4 < 5 ? 'Kichik' : 'Katta'}")
    private String turnaryoepration;
}
