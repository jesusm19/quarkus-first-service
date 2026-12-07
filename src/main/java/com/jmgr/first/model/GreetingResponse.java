package com.jmgr.first.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "greetingResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class GreetingResponse {
    private String name;
    private int age;
    private String message;

    public GreetingResponse() {
    }

    public GreetingResponse(String name, int age, String message) {
        this.name = name;
        this.age = age;
        this.message = message;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMessage() {
        return message;
    }

    public String name() {
        return name;
    }

    public int age() {
        return age;
    }

    public String message() {
        return message;
    }
}
