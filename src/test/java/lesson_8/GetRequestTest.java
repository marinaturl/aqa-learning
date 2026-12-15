package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetRequestTest {

    @Test
    void testGetRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .when()
                .get("get?foo1=bar1&foo2=bar2")
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.user-agent", equalTo("Apache-HttpClient/4.5.14 (Java/23.0.2)"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }
}
