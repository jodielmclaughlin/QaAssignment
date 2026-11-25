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
        int maxAttempts = 10;
        int waitBetweenAttempts = 1000;

        for(int attempt = 1; attempt <= maxAttempts; attempt++){
            try{
                given().baseUri(ConfigReader.baseUrl()).get("/actuator/health").then().statusCode(200);

                return;
            }
            catch (Exception exception){
                if(attempt == maxAttempts){
                    throw new IllegalStateException("API did not become available after " + maxAttempts + " attempts", exception);
                }
            }
            try{
                Thread.sleep(waitBetweenAttempts);
            }catch (InterruptedException interruptedException){
                Thread.currentThread().interrupt();

                throw new IllegalStateException(
                        "Interrupted while waiting for API", interruptedException
                );
            }
        }
    }

    @Before
    public void resetContext(){
        context.reset();
    }
}