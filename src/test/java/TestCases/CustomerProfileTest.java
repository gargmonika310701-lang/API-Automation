package TestCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;


import Clients.CustomerProfileClient;
import Payloads.ClientRegisterRequest;
import Utils.RequestBuilderRegister;

import io.restassured.response.Response;

public class CustomerProfileTest {
    @Test(priority = 1)
	public void verifyClientRegister() {
		// TODO Auto-generated method stub
		CustomerProfileClient client = new CustomerProfileClient();
		ClientRegisterRequest request = RequestBuilderRegister.createClientRegister();
		

	    String token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJNb2JpbGVObyI6Ijk5OTYxMjcwNTEiLCJJc0N1c3RvbWVyIjoidHJ1ZSIsInJvbGUiOiJDdXN0b21lciIsIkxvZ2luSUQiOiIwIiwiU3ViU291cmNlIjoiTVlBQ0NBUFAiLCJDdXN0b21lcklEIjoiNzc2MjI4MzMiLCJMb2dpbk1lZGl1bSI6IkxPR0lOX1dJVEhfV0hBVFNBUFAiLCJTb3VyY2UiOiJNWUFDQ0FQUCIsIklzQXBwRmxvdyI6InRydWUiLCJWSUQiOiJuL3cvTEpQdHppQkNob3ZFaHY0d3k2K1ROeXc2b3NRRlVHbURqbnFiYjZnbHhibWZDMnVxMlhCSTMveUY3SmJyIiwiaHR0cDovL3NjaGVtYXMueG1sc29hcC5vcmcvd3MvMjAwNS8wNS9pZGVudGl0eS9jbGFpbXMvbW9iaWxlcGhvbmUiOiI5OTk2MTI3MDUxIiwidW5pcXVlX25hbWUiOiJNb25pa2EgR2FyZyIsIkFnZW50SUQiOjAsIkNvdW50cnlDb2RlIjoiOTEiLCJTZXNzaW9uSUQiOiI2OWNhMDdmMTNlNWUwZWJlZDljZDAwMmUiLCJlbWFpbCI6Imdhcmdtb25pa2EzMTA3MDFAZ21haWwuY29tIiwiaWF0IjoxNzc0ODQ3OTg1LCJuYmYiOjE3NzQ4NDc5ODUsImV4cCI6MTgwNjM4Mzk4NX0.qdeF1Pm3H3Yhsx3V4OtzwIPYi75cesr7exzIGKI48kU\n";
	    		

	    
	 
	    
	        Response response = client.clientRegister(token, request);

	       response.then().log().all();

	        AssertJUnit.assertEquals(response.getStatusCode(), 200);
	        System.out.println(response.getBody().asString());
	        System.out.println();
	        System.out.println("ClientRegister is passed successfull");
	        System.out.println("ClientRegister is failed successfull");
	    

	}

}
