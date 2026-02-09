package core.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiRequestBuilder {

    private RequestSpecification spec;

    public ApiRequestBuilder() {
        this.spec = ApiSpecFactory.defaultSpec();
    }

    public ApiRequestBuilder withAuth() {
        spec.header("Authorization", "Bearer " + ApiAuthManager.getToken());
        return this;
    }

    public ApiRequestBuilder withBody(Object body) {
        spec.body(body);
        return this;
    }

    public Response post(String endpoint) {
        Response response = spec.post(endpoint);
        ApiContext.setResponse(response);
        return response;
    }

    public Response get(String endpoint) {
        Response response = spec.get(endpoint);
        ApiContext.setResponse(response);
        return response;
    }
}

