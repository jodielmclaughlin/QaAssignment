package com.example.qaassignment.shared;

import com.example.qaassignment.config.ConfigReader;
import com.example.qaassignment.support.ScenarioContext;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

import static io.restassured.RestAssured.given;

public class Hooks {

    private final ScenarioContext context;

    public Hooks(ScenarioContext context){
        this.context = context;
    }

    @BeforeAll
    public static void waitForAPI(){
        AwaitilityUtils.waitForCondition(() -> {
            try{
                given().baseUri(ConfigReader.baseUrl()).get();

                return true;
            }
            catch (Exception exception){
                return false;
            }
        });
    }

    @Before
    public void resetContext(){
        context.reset();
    }
}