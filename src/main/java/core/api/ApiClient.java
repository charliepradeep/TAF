package core.api;

public final class ApiClient {

    private ApiClient() {}

    public static ApiRequestBuilder request() {
        return new ApiRequestBuilder();
    }
}