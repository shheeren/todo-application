package com.qacart.todo.steps;

import com.github.javafaker.Faker;
import com.qacart.todo.apis.UserApis;
import com.qacart.todo.models.User;
import io.restassured.response.Response;

public class UserSteps {

    public static User generateUser(){
        Faker faker = new Faker();
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = faker.internet().emailAddress();
        String password = "ilikeQa123";

        User user = new User(firstName, lastName, email, password);
        return user;
    }

    public static User getRegisteredUser(){
        User user = generateUser();
        UserApis.Register(user);
        return user;
    }
    public static String getusertoken(){
        User user = generateUser();
       Response response = UserApis.Register(user);
       return response.body().path("access_token");

    }
}