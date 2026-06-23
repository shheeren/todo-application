package com.qacart.todo.steps;

import com.github.javafaker.Faker;
import com.qacart.todo.apis.TodoApis;
import com.qacart.todo.models.TODO;
import io.restassured.response.Response;

public class TodoSteps {
    public static TODO generatetodo(){
        Faker faker = new Faker();
        String item = faker.book().title();
        boolean isCompleted = false;
        return new TODO(isCompleted,item);

    }
    public static String gettodoID(TODO todo, String accesstoken){
        Response response = TodoApis.AddTodo(todo, accesstoken);
        return response.body().path("_id");
    }

}
