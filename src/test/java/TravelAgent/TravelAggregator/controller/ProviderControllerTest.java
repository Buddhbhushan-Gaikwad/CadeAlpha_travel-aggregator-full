package TravelAgent.TravelAggregator.controller;

import TravelAgent.TravelAggregator.base.BaseTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

class ProviderControllerTest extends BaseTest {

    @Test
    void shouldCreateProvider() {

        String payload = """
        {
          "name": "RedBusTest",
          "type": "bus",
          "rating": 4.5,
          "websiteUrl": "https://www.redbus.in",
          "isPartnered": true
        }
        """;

        given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/api/providers")
                .then()
                .statusCode(200)
                .body("providerId", notNullValue())
                .body("name", equalTo("RedBusTest"))
                .body("type", equalTo("bus"))
                .body("isPartnered", equalTo(true));
    }

    @Test
    void shouldGetProvidersByType_caseInsensitive() {

        given()
                .when()
                .get("/api/providers/type/BUS")
                .then()
                .statusCode(200)
                .body("type", everyItem(equalTo("bus")));
    }
}
