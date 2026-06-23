package com.qacart.todo.apis;

import com.qacart.todo.base.Specs;
import com.qacart.todo.data.Route;
import com.qacart.todo.models.TODO;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class TodoApis {
    public static Response AddTodo(TODO todo, String accesstoken){
        return given()
                .spec(Specs.getRequestSpec())

                .body(todo)
                .auth().oauth2(accesstoken)
                .when()
                .post(Route.TODOS_ROUTE)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response gettodo(String todoId, String accesstoken){
        return given()

                .spec(Specs.getRequestSpec())
                .auth().oauth2(accesstoken)
                .when()
                .get(Route.TODOS_ROUTE + todoId)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response deletetodo(String todoId, String accesstoken){
        return given()
                .spec(Specs.getRequestSpec())
                .auth().oauth2(accesstoken)
                .when()
                .delete(Route.TODOS_ROUTE + todoId)
                .then()
                .log().all()
                .extract().response();
    }
}