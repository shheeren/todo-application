package com.qacart.todo.base;

import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class Specs {
    //method specification
    public static RequestSpecification getRequestSpec(){
     return given()
                .baseUri("https://qacart-todo.herokuapp.com")
                .contentType("application/json");



    }

}
