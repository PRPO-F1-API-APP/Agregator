package com.F1.app.agregator.api;

import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.equalTo;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@QuarkusTest
class DirkeVirTest {

    @Test
    void koledarJeUrejenPoKrogu() {
        when().get("/dirke?sezona=2026")
        .then()
            .statusCode(200)
            .contentType("application/json")
            .body("items.krog", contains(7, 14, 20, 23))
            .body("total", equalTo(4));
    }

    @Test
    void stranKoledarjaOhraniSteviloVsehDirk() {
        when().get("/dirke?sezona=2026&limit=1&offset=2")
        .then()
            .statusCode(200)
            .body("items.id", contains("interlagos-2026"))
            .body("total", equalTo(4));
    }

    @Test
    void sezonaBrezDirkVrnePrazenSeznam() {
        when().get("/dirke?sezona=2030")
        .then()
            .statusCode(200)
            .body("items", empty())
            .body("total", equalTo(0));
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
        "/dirke                       | Parameter sezona je obvezen.",
        "/dirke?sezona=2022           | Parameter sezona mora biti vsaj 2023.",
        "/dirke?sezona=2026&limit=0   | Parameter limit mora biti vsaj 1.",
        "/dirke?sezona=2026&limit=101 | Parameter limit je lahko največ 100.",
        "/dirke?sezona=2026&offset=-1 | Parameter offset mora biti vsaj 0.",
        "/dirke?sezona=abc            | Vrednost parametra ni veljavno celo število."
    })
    void neveljavenParameterVrne422(String pot, String razlog) {
        preveriProblem(when().get(pot).then(), 422, "/problemi/neveljaven-vnos", razlog)
            .body("title", equalTo("Neveljaven vnos"))
            .body("instance", equalTo("/api/v1/dirke"));
    }

    @Test
    void vrneEnoDirko() {
        when().get("/dirke/interlagos-2026")
        .then()
            .statusCode(200)
            .contentType("application/json")
            .body("id", equalTo("interlagos-2026"))
            .body("sezona", equalTo(2026))
            .body("krog", equalTo(20))
            .body("naziv", equalTo("Brazilian Grand Prix"))
            .body("proga", equalTo("Autódromo José Carlos Pace"))
            .body("drzava", equalTo("Brazil"))
            .body("datum", equalTo("2026-11-08"))
            .body("zacetek", equalTo("2026-11-08T17:00:00Z"))
            .body("status", equalTo("KONCANA"));
    }

    @Test
    void neobstojecaDirkaVrne404() {
        preveriProblem(when().get("/dirke/monza-2031").then(), 404,
                "/problemi/dirka-ne-obstaja", "Dirka monza-2031 ni v koledarju.")
            .body("instance", equalTo("/api/v1/dirke/monza-2031"));
    }

    @Test
    void rezultatLociManjkajocRezultatOdNeobstojeceDirke() {
        preveriProblem(when().get("/dirke/interlagos-2026/rezultat").then(), 404,
                "/problemi/rezultat-ni-na-voljo", "Rezultat dirke interlagos-2026 še ni uvožen.");
        preveriProblem(when().get("/dirke/monza-2031/rezultat").then(), 404,
                "/problemi/dirka-ne-obstaja", "Dirka monza-2031 ni v koledarju.");
    }

    @Test
    void neznanaPotVrne404() {
        preveriProblem(when().get("/ne-obstaja").then(), 404, "about:blank", "Ta pot ne obstaja.");
    }

    private static ValidatableResponse preveriProblem(
            ValidatableResponse odgovor, int status, String type, String detail) {
        return odgovor
            .statusCode(status)
            .contentType("application/problem+json")
            .body("type", equalTo(type))
            .body("status", equalTo(status))
            .body("detail", equalTo(detail));
    }
}
