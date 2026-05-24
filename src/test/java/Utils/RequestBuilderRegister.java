package Utils;

import java.io.InputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

import Payloads.ClientRegisterRequest;


public class RequestBuilderRegister {
	 public static ClientRegisterRequest createClientRegister() {

	        try {
	            ObjectMapper mapper = new ObjectMapper();

	            InputStream is = RequestBuilderRegister.class
	                    .getClassLoader()
	                    .getResourceAsStream("testData/ClientRegisterdata.json");

	            return mapper.readValue(is, ClientRegisterRequest.class);

	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }
	    }

}
