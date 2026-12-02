package api;

import io.qameta.allure.Description;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ChainedCrudApiTest {

    private int createdPostId;
    private final int validPostId = 1;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://typicode.com";
        // Automatically logs all REST-assured requests & responses into Allure
        RestAssured.filters(new AllureRestAssured());
    }

    @Test(priority = 1)
    @Description("Step 1: Create a new post via POST /posts")
    public void step1_createPost() {
        String payload = """
            {
                "title": "foo",
                "body": "bar",
                "userId": 1
            }
            """;

        createdPostId =
                given()
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post("/posts")
                        .then()
                        .statusCode(201)
                        .body("title", equalTo("foo"))
                        .body("userId", equalTo(1))
                        .extract()
                        .path("id");
    }

    @Test(priority = 2, dependsOnMethods = "step1_createPost")
    @Description("Step 2: Retrieve post details via GET /posts/{id}")
    public void step2_getPost() {
        given()
                .pathParam("id", validPostId)
                .when()
                .get("/posts/{id}")
                .then()
                .statusCode(200)
                .body("id", equalTo(validPostId))
                .body("title", not(emptyOrNullString()));
    }

    @Test(priority = 3, dependsOnMethods = "step2_getPost")
    @Description("Step 3: Partially update post title via PATCH /posts/{id}")
    public void step3_patchPost() {
        String patchPayload = """
            {
                "title": "Updated Title via PATCH"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .pathParam("id", validPostId)
                .body(patchPayload)
                .when()
                .patch("/posts/{id}")
                .then()
                .statusCode(200)
                .body("title", equalTo("Updated Title via PATCH"));
    }

    @Test(priority = 4, dependsOnMethods = "step3_patchPost")
    @Description("Step 4: Delete post via DELETE /posts/{id}")
    public void step4_deletePost() {
        given()
                .pathParam("id", validPostId)
                .when()
                .delete("/posts/{id}")
                .then()
                .statusCode(200);
    }
}