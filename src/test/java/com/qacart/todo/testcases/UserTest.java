package com.qacart.todo.testcases;

import com.qacart.todo.apis.UserApis;
import com.qacart.todo.data.ErrorMessages;
import com.qacart.todo.models.Error;
import com.qacart.todo.models.User;
import com.qacart.todo.steps.UserSteps;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

public class UserTest {

    @Test
    public void ShouldBeAbleToRegister(){
        User user = UserSteps.generateUser();
        Response response = UserApis.Register(user);
        User returneduser = response.body().as(User.class);

        assertThat(response.statusCode(), equalTo(201));
        assertThat(returneduser.getFirstName(), equalTo(user.getFirstName()));
    }

    @Test
    public void ShouldNotBeAbleToRegisterWithTheSameEmail(){
        User user = UserSteps.getRegisteredUser();
        Response response = UserApis.Register(user);

        Error returnederror = response.body().as(Error.class);
        assertThat(response.statusCode(), equalTo(400));
        assertThat(returnederror.getMessage(), equalTo(ErrorMessages.EMAIL_IS_ALREADY_REGISTERD));
    }

    @Test
    public void ShouldBEAbleToLogin(){
        User user = UserSteps.getRegisteredUser();
        User loginData = new User(user.getEmail(), user.getPassword());

        Response response = UserApis.login(loginData);

        User returnedUser = response.body().as(User.class);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(returnedUser.getFirstName(), equalTo(user.getFirstName()));
        assertThat(returnedUser.getAccesstoken(), not(equalTo(null)));
    }

    @Test
    public void ShouldNotBeAbleToLoginWithIncorrectPassword(){
        User user = UserSteps.getRegisteredUser();
        User loginData = new User(user.getEmail(), "wrongPassword");

        Response response = UserApis.login(loginData);

        Error returnedError = response.body().as(Error.class);

        assertThat(response.statusCode(), equalTo(401));
        assertThat(returnedError.getMessage(), equalTo(ErrorMessages.INCORRECT_INCREDINTIALS));
    }
}