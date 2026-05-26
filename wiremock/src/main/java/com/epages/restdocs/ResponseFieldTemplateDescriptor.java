package com.epages.restdocs;

public class ResponseFieldTemplateDescriptor {

    /**
     * Create a descriptor defining the replacement of a response field with a response template.
     * See http://wiremock.org/docs/response-templating/ for details.
     *
     * @param path jsonPath expression of the field to be replaced
     */
    public ResponseFieldTemplateDescriptor(String path) {
        this.path = path;
    }

    private final String path;

    private String wireMockTemplateExpression;

    private String uriTemplateVariableName;

    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWireMockTemplateExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUriTemplateVariableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Use a WireMock response template expression to replace the value at <code>path</code>.
     * Expressions can be used as described in the <a href="http://wiremock.org/docs/response-templating/">WireMock Response Templating documentation</a>
     * Note that <code>replacedWithUriTemplateVariableValue</code> and <code>replacedWithWireMockTemplateExpression</code> cannot be used together.
     * @param expression the Wiremock response template expression (state without curly braces - e.g <code>request.requestLine.pathSegments.[1]</code>)
     */
    public ResponseFieldTemplateDescriptor replacedWithWireMockTemplateExpression(String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The name of the URI template variable to use as a replacement.
     * This requires the use of URI templates using the methods in <code>org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders</code> that take a <code>urlTemplate</code> parameter.
     *
     * Note that <code>replacedWithUriTemplateVariableValue</code> and <code>replacedWithWireMockTemplateExpression</code> cannot be used together.
     * @param uriTemplateVariableName the name of the variable in the URI template of the request
     */
    public ResponseFieldTemplateDescriptor replacedWithUriTemplateVariableValue(String uriTemplateVariableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
