package Clients;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import Payloads.ClientRegisterRequest;
import Routes.Routes;
import Utils.HeaderBuilder;

public class CustomerProfileClient {
	
	public Response clientRegister(String token, ClientRegisterRequest request) {

        return RestAssured
                .given()
                .baseUri(Routes.BASE_URL)
                .basePath(Routes.Client_Register)
                .headers(HeaderBuilder.getHeaders(token))
                .body(request)
                .when()
                .post();
    }

}
