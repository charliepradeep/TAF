package core.api;

import io.restassured.response.Response;

public final class ApiContext {

    private static final ThreadLocal<Response> RESPONSE = new ThreadLocal<>();

    private ApiContext() {}

    public static void setResponse(Response response) {
        RESPONSE.set(response);
    }

    public static Response getResponse() {
        return RESPONSE.get();
    }

    public static void clear() {
        RESPONSE.remove();
    }
}
