package core.api;

import core.config.ConfigManager;
import io.qameta.allure.Allure;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class ApiLogger implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification req,
                           FilterableResponseSpecification res,
                           FilterContext ctx) {

        if (ConfigManager.getBoolean("api.log.request")) {
            Allure.addAttachment(
                    "API Request",
                    req.getMethod() + " " + req.getURI() + "\n" +
                            req.getHeaders() + "\n" +
                            (req.getBody() != null ? req.getBody().toString() : "")
            );
        }

        Response response = ctx.next(req, res);

        if (ConfigManager.getBoolean("api.log.response")) {
            Allure.addAttachment(
                    "API Response",
                    response.getStatusLine() + "\n" +
                            response.asPrettyString()
            );
        }

        return response;
    }
}
