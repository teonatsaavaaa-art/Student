package org.example;


import net.datafaker.Faker;

public class Main {
    public static void main(String[] args) {
        Faker faker = new Faker();


        Student student = new Student();
        student.setName(faker.name().fullName());
        student.setAge(faker.number().numberBetween(18, 33));
        student.setGrade(faker.number().randomDouble(2, 50, 70));


        System.out.println(student);
    }
}

