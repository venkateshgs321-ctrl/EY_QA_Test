package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.hamcrest.text.IsEmptyString.emptyOrNullString;

public class APITest {

    @BeforeClass
    public void setupBaseUri(){
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void verifyGetSingle(){

        given()
           .log().uri()
                .pathParam("id",1 )
       .when()
                .get("/posts/{id}")
        .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", not(emptyOrNullString()));
    }

    @Test
    public void createPostId(){

     String   requestPayload = """
                {
                  "title" : "foo",
                  "body" : "bar",
                  "userId": 1
                }
                """;

     given()
             .contentType(ContentType.JSON)
             .body(requestPayload)
     .when()
             .post("/posts")
     .then()
             .log().body()
             .log().status()
             .statusCode(201)
             .body("title", not(emptyOrNullString()))
             .body("userId", equalTo(1))
             .body("id", notNullValue());

    }


}
