package com.jmgr.first.service;

import com.jmgr.first.model.GreetingResponse;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Arrays;
import java.util.stream.Collectors;

@ApplicationScoped
public class GreetingCsvService {

    public String createGreetingCsv(GreetingResponse greetingResponse) {
        return "name,age,message\r\n"
                + csvRecord(greetingResponse.getName(), Integer.toString(greetingResponse.getAge()),
                greetingResponse.getMessage());
    }

    private String csvRecord(String... values) {
        return Arrays.stream(values)
                .map(value -> "\"" + value.replace("\"", "\"\"") + "\"")
                .collect(Collectors.joining(",")) + "\r\n";
    }
}
