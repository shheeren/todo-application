package com.qacart.todo.testcases;

import com.qacart.todo.apis.TodoApis;
import com.qacart.todo.data.ErrorMessages;
import com.qacart.todo.models.TODO;
import com.qacart.todo.steps.TodoSteps;
import com.qacart.todo.steps.UserSteps;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class TodoTest {
//    String body = "{\n" +
//            "  \"isCompleted\": false,\n" +
//            "  \"item\": \"Learn Appium\"\n" +
//            "}";

    @Test
    public void ShouldBeAbleToAddTodo(){
        String accesstoken = UserSteps.getusertoken();
        TODO todo = TodoSteps.generatetodo();


        Response response = TodoApis.AddTodo(todo,accesstoken);
        TODO returnedtodo = response.body().as(TODO.class);
        assertThat(response.statusCode(),equalTo(201));
        assertThat(returnedtodo.getItem(),equalTo(todo.getItem()));

//                .assertThat().statusCode(201)
//                .assertThat().body("item",equalTo("Learn Appium"));

    }

    @Test
    public void ShouldBeNotAbleToAddTodoWithoutFullInputs(){
        TODO todo = new TODO("Learn Appium");
        String accesstoken =UserSteps.getusertoken();
        Response response = TodoApis.AddTodo(todo,accesstoken);
        Error returnedError = response.body().as(Error.class);
        assertThat(response.statusCode(),equalTo(400));
        assertThat(returnedError.getMessage(),equalTo(ErrorMessages.IS_COMPLETED_IS_REQUIRED));
//                    .assertThat().statusCode(400)
//                    .assertThat().body("message",equalTo("\"isCompleted\" is required"));

    }

    @Test
    public void ShouldBeAbleToGetATodoByID(){
        String accesstoken = UserSteps.getusertoken();
        TODO todo = TodoSteps.generatetodo();
        Response responseAdd = TodoApis.AddTodo(todo, accesstoken);
        String todoId = responseAdd.body().as(TODO.class).getId();

        Response response = TodoApis.gettodo(todoId, accesstoken);

        TODO returnedtodo = response.body().as(TODO.class);
        assertThat(response.statusCode(), equalTo(200));
        assertThat(returnedtodo.getItem(), equalTo(todo.getItem()));
//        assertThat().statusCode(200)
//        assertThat().body("item",equalTo("Learn Appium"));
    }

    @Test
    public void ShouldBeAbleToDeleteTodo(){
        String accesstoken = UserSteps.getusertoken();
        TODO todo = TodoSteps.generatetodo();
        String todoId = TodoSteps.gettodoID(todo, accesstoken);

        Response response = TodoApis.deletetodo(todoId, accesstoken);

        assertThat(response.statusCode(), equalTo(200));
        TODO returnedtodo = response.body().as(TODO.class);
        assertThat(returnedtodo.getItem(), equalTo(todo.getItem()));
        assertThat(returnedtodo.getIsCompleted(), equalTo(false));
//        assertThat().statusCode(200)
//        assertThat().body("item",equalTo("Learn Appium"));
    }

}