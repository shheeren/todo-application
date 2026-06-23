package com.qacart.todo.apis;

import com.qacart.todo.data.Route;
import com.qacart.todo.models.User;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UserApis {
    public static Response Register(User user){
        return given()
                .baseUri("https://qacart-todo.herokuapp.com")
                .contentType("application/json")
                .body(user)
                .when().post(Route.REGISTER_ROUTE)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response login(User user){
        return given()
                .baseUri("https://qacart-todo.herokuapp.com")
                .contentType("application/json")
                .body(user)
                .when().post(Route.LOGIN_ROUTE)
                .then()
                .log().all()
                .extract().response();
    }
}