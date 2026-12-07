package com.jmgr.first;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.MediaType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class UserResourceTest {

    @Test
    void createUserReturnsUserAsJson() {
        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": "Jane Doe",
                          "firstName": "Jane",
                          "lastName": "Doe",
                          "age": 30,
                          "email": "jane.doe@example.com"
                        }
                        """)
                .when().post("/users")
                .then()
                .statusCode(200)
                .contentType(MediaType.APPLICATION_JSON)
                .body("name", is("Jane Doe"))
                .body("firstName", is("Jane"))
                .body("lastName", is("Doe"))
                .body("age", is(30))
                .body("email", is("jane.doe@example.com"));
    }

    @Test
    void createUserRejectsInvalidFields() {
        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": "Jane Doe",
                          "firstName": "Jane",
                          "lastName": "Doe",
                          "age": -1,
                          "email": "jane.doe@example.com"
                        }
                        """)
                .when().post("/users")
                .then()
                .statusCode(400);

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": "Jane Doe",
                          "firstName": "Jane",
                          "lastName": "Doe",
                          "age": 30,
                          "email": "not-an-email"
                        }
                        """)
                .when().post("/users")
                .then()
                .statusCode(400);

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": " ",
                          "firstName": "Jane",
                          "lastName": "Doe",
                          "age": 30,
                          "email": "jane.doe@example.com"
                        }
                        """)
                .when().post("/users")
                .then()
                .statusCode(400);
    }
}
