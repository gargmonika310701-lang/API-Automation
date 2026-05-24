package Utils;

import java.util.HashMap;
import java.util.Map;

public class HeaderBuilder {
	public static Map<String, String> getHeaders(String token) {

        Map<String, String> headers = new HashMap<>();

        headers.put("Accept", "application/json");
        headers.put("Content-Type", "application/json");
        headers.put("clientkey", "ecf34efcn834");
        headers.put("Authorization", "Bearer " + token);
        headers.put("x-pb-platform", "2");
        headers.put("version", "v3");
        headers.put("x-pb-app-version", "5.3.2");
        headers.put("x-pb-client-id", "1");
        
        return headers;
    }

}
