package com.jmgr.first;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.MediaType;
import org.junit.jupiter.api.Test;
import org.openpdf.text.pdf.PdfReader;
import org.openpdf.text.pdf.parser.PdfTextExtractor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.startsWith;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void helloReturnsGreetingAsJson() {
        given()
                .when().get("/hello")
                .then()
                .statusCode(200)
                .contentType(MediaType.APPLICATION_JSON)
                .body("name", is("Jesus"))
                .body("age", is(37))
                .body("message", is("Hello from Quarkus REST"));
    }

    @Test
    void helloReturnsGreetingAsXml() {
        given()
                .accept(MediaType.APPLICATION_XML)
                .when().get("/hello")
                .then()
                .statusCode(200)
                .contentType(MediaType.APPLICATION_XML)
                .body(containsString("<name>Jesus</name>"))
                .body(containsString("<age>37</age>"))
                .body(containsString("<message>Hello from Quarkus REST</message>"));
    }

    @Test
    void helloReturnsGreetingAsPdf() throws IOException {
        byte[] pdf = given()
                .accept("application/pdf")
                .when().get("/hello")
                .then()
                .statusCode(200)
                .contentType("application/pdf")
                .header("Content-Disposition", containsString("greeting.pdf"))
                .extract().asByteArray();

        assertThat(new String(pdf, StandardCharsets.ISO_8859_1), startsWith("%PDF-"));
        PdfReader reader = new PdfReader(pdf);
        String pdfText = new PdfTextExtractor(reader).getTextFromPage(1);
        reader.close();
        assertThat(pdfText, containsString("Jesus"));
        assertThat(pdfText, containsString("37"));
        assertThat(pdfText, containsString("Hello from Quarkus REST"));
    }

    @Test
    void helloReturnsGreetingAsCsv() {
        given()
                .accept("text/csv")
                .when().get("/hello")
                .then()
                .statusCode(200)
                .contentType(containsString("text/csv"))
                .header("Content-Disposition", containsString("greeting.csv"))
                .body(is("name,age,message\r\n\"Jesus\",\"37\",\"Hello from Quarkus REST\"\r\n"));
    }

    @Test
    void namePathParameterReturnsNameAsJson() {
        given()
                .accept(MediaType.APPLICATION_JSON)
                .when().get("/hello/John")
                .then()
                .statusCode(200)
                .contentType(MediaType.APPLICATION_JSON)
                .body("name", is("John"));
    }

    @Test
    void namePathParameterAcceptsMinimumAndMaximumLength() {
        given()
                .when().get("/hello/John")
                .then()
                .statusCode(200);

        given()
                .when().get("/hello/1234567890")
                .then()
                .statusCode(200);
    }

    @Test
    void namePathParameterRejectsNamesOutsideLengthRange() {
        given()
                .when().get("/hello/Ann")
                .then()
                .statusCode(400);

        given()
                .when().get("/hello/12345678901")
                .then()
                .statusCode(400);
    }

    @Test
    void parametersEndpointReturnsQueryParamAndHeaderAsJson() {
        given()
                .queryParam("queryParam", "query-value")
                .queryParam("age", 25)
                .header("X-Custom-Header", "header-value")
                .accept(MediaType.APPLICATION_JSON)
                .when().get("/hello/parameters")
                .then()
                .statusCode(200)
                .contentType(MediaType.APPLICATION_JSON)
                .body("queryParam", is("query-value"))
                .body("age", is(25))
                .body("headerValue", is("header-value"));
    }

    @Test
    void parametersEndpointRejectsMissingQueryParam() {
        given()
                .queryParam("age", 25)
                .header("X-Custom-Header", "header-value")
                .when().get("/hello/parameters")
                .then()
                .statusCode(400);
    }

    @Test
    void parametersEndpointRejectsMissingHeader() {
        given()
                .queryParam("queryParam", "query-value")
                .queryParam("age", 25)
                .when().get("/hello/parameters")
                .then()
                .statusCode(400);
    }

    @Test
    void parametersEndpointRejectsMissingOrNegativeAge() {
        given()
                .queryParam("queryParam", "query-value")
                .header("X-Custom-Header", "header-value")
                .when().get("/hello/parameters")
                .then()
                .statusCode(400);

        given()
                .queryParam("queryParam", "query-value")
                .queryParam("age", -1)
                .header("X-Custom-Header", "header-value")
                .when().get("/hello/parameters")
                .then()
                .statusCode(400);
    }

    @Test
    void parametersEndpointRejectsBlankValues() {
        given()
                .queryParam("queryParam", " ")
                .queryParam("age", 25)
                .header("X-Custom-Header", "header-value")
                .when().get("/hello/parameters")
                .then()
                .statusCode(400);

        given()
                .queryParam("queryParam", "query-value")
                .queryParam("age", 25)
                .header("X-Custom-Header", "")
                .when().get("/hello/parameters")
                .then()
                .statusCode(400);
    }

    @Test
    void openApiIsAvailable() {
        given().when().get("/q/openapi").then().statusCode(200);
    }

    @Test
    void swaggerUiIsAvailable() {
        given().when().get("/swagger-ui").then().statusCode(200);
    }
}
