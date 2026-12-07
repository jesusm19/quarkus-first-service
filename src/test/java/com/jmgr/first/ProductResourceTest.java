package com.jmgr.first;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.MediaType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class ProductResourceTest {

    @Test
    void createProductReturnsProductAsJson() {
        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": "Keyboard",
                          "price": 49.99,
                          "quantity": 0
                        }
                        """)
                .when().post("/products")
                .then()
                .statusCode(200)
                .contentType(MediaType.APPLICATION_JSON)
                .body("name", is("Keyboard"))
                .body("price", is(49.99f))
                .body("quantity", is(0));
    }

    @Test
    void createProductRejectsInvalidFields() {
        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": "Keyboard",
                          "quantity": 3
                        }
                        """)
                .when().post("/products")
                .then()
                .statusCode(400);

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": " ",
                          "price": 49.99,
                          "quantity": 3
                        }
                        """)
                .when().post("/products")
                .then()
                .statusCode(400);

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": "Keyboard",
                          "price": 0,
                          "quantity": 3
                        }
                        """)
                .when().post("/products")
                .then()
                .statusCode(400);

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body("""
                        {
                          "name": "Keyboard",
                          "price": 49.99,
                          "quantity": -1
                        }
                        """)
                .when().post("/products")
                .then()
                .statusCode(400);
    }
}
