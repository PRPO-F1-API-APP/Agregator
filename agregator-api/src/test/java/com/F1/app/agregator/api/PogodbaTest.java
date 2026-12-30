package com.F1.app.agregator.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasKey;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

@QuarkusTest
class PogodbaTest {

    @Test
    void aplikacijaObjaviNasoPogodbo() {
        given()
            .accept(ContentType.JSON)
        .when()
            .get("/q/openapi")
        .then()
            .statusCode(200)
            .body("info.title", equalTo("Agregator API"))
            .body("paths", hasKey("/dirke/{dirkaId}"));
    }
}
