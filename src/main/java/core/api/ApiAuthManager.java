package core.api;

import io.restassured.response.Response;

public final class ApiAuthManager {

    private static final ThreadLocal<String> TOKEN = new ThreadLocal<>();

    private ApiAuthManager() {}

    public static void setToken(Response response) {

        if (response == null || response.getBody() == null) {
            throw new RuntimeException("Response is null – cannot extract token");
        }

        String contentType = response.getContentType();

        if (contentType == null || !contentType.contains("application/json")) {
            throw new RuntimeException(
                    "Response is not JSON. Content-Type: " + contentType +
                            "\nBody:\n" + response.asString()
            );
        }

        String token = response.jsonPath().getString("accessToken");

        if (token == null || token.isBlank()) {
            throw new RuntimeException(
                    "Token not found in response.\nBody:\n" + response.asString()
            );
        }

        TOKEN.set(token);
    }

    public static String getToken() {
        return TOKEN.get();
    }
}
