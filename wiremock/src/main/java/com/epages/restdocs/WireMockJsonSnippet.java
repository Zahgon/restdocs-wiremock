package com.epages.restdocs;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.restdocs.RestDocumentationContext;
import org.springframework.restdocs.operation.*;
import org.springframework.restdocs.snippet.RestDocumentationContextPlaceholderResolverFactory;
import org.springframework.restdocs.snippet.Snippet;
import org.springframework.restdocs.snippet.StandardWriterResolver;
import org.springframework.restdocs.snippet.WriterResolver;
import org.springframework.restdocs.templates.TemplateFormat;
import org.springframework.util.StringUtils;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.util.UriTemplate;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static java.util.Collections.singletonList;
import static org.springframework.restdocs.generate.RestDocumentationGenerator.ATTRIBUTE_NAME_URL_TEMPLATE;

final class WireMockJsonSnippet implements Snippet {

    private static final String SNIPPET_NAME = "wiremock-stub";

    static final TemplateFormat TEMPLATE_FORMAT = new TemplateFormat() {

        @Override
        public String getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFileExtension() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private List<ResponseFieldTemplateDescriptor> responseFieldTemplateDescriptors;

    WireMockJsonSnippet(ResponseFieldTemplateDescriptor[] responseFieldTemplateDescriptors) {
        this.responseFieldTemplateDescriptors = Arrays.asList(responseFieldTemplateDescriptors);
    }

    @Override
    public void document(Operation operation) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String toJsonString(Operation operation) throws JsonProcessingException {
        return new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT).writeValueAsString(createModel(operation));
    }

    protected Map<Object, Object> createModel(Operation operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If ATTRIBUTE_NAME_URL_TEMPLATE is present use it to build a urlPattern instead of a urlPath.
     *
     * This allows for more flexible request matching when the path contains variable elements.
     *
     * ATTRIBUTE_NAME_URL_TEMPLATE is present if the urlTemplate factore methods of RestDocumentationRequestBuilders are used.
     *
     * @param operation
     * @param requestBuilder
     */
    private void urlPathOrUrlPattern(Operation operation, Maps.Builder<Object, Object> requestBuilder) {
        String urlTemplate = (String) operation.getAttributes().get(ATTRIBUTE_NAME_URL_TEMPLATE);
        if (StringUtils.isEmpty(urlTemplate)) {
            requestBuilder.put("urlPath", operation.getRequest().getUri().getRawPath());
        } else {
            UriTemplate uriTemplate = new UriTemplate(urlTemplate);
            UriComponentsBuilder uriTemplateBuilder = UriComponentsBuilder.fromUriString(urlTemplate);
            Maps.Builder<String, String> uriVariables = Maps.builder();
            for (String variableName : uriTemplate.getVariableNames()) {
                uriVariables.put(variableName, "[^/]+");
            }
            String uriPathRegex = uriTemplateBuilder.buildAndExpand(uriVariables.build()).getPath();
            requestBuilder.put("urlPathPattern", uriPathRegex);
        }
    }

    private Map<Object, Object> responseHeaders(OperationResponse response) {
        Maps.Builder<Object, Object> responseHeaders = Maps.builder();
        for (Map.Entry<String, List<String>> e : response.getHeaders().entrySet()) {
            List<String> values = e.getValue();
            if (!values.isEmpty()) {
                responseHeaders.put(e.getKey(), values.get(0));
            }
        }
        return responseHeaders.build();
    }

    private Map<Object, Object> queryParams(Operation operation) {
        Maps.Builder<Object, Object> queryParams = Maps.builder();
        QueryParameters queryStringParameters = QueryParameters.from(operation.getRequest());
        for (Map.Entry<String, List<String>> e : queryStringParameters.entrySet()) {
            List<String> values = e.getValue();
            if (!values.isEmpty() && !values.get(0).isEmpty()) {
                queryParams.put(e.getKey(), Maps.of("equalTo", values.get(0)));
            }
        }
        return queryParams.build();
    }

    private String responseBody(Operation operation) {
        OperationResponse response = operation.getResponse();
        String urlTemplateString = (String) operation.getAttributes().get(ATTRIBUTE_NAME_URL_TEMPLATE);
        return new ResponseTemplateProcessor(responseFieldTemplateDescriptors, urlTemplateString != null ? new UriTemplate(urlTemplateString) : null, response.getContentAsString()).replaceTemplateFields();
    }

    private Map<Object, Object> requestHeaders(OperationRequest request) {
        Maps.Builder<Object, Object> requestHeaders = Maps.builder();
        for (Map.Entry<String, List<String>> e : request.getHeaders().entrySet()) {
            if ("content-type".equalsIgnoreCase(e.getKey()) || "accept".equalsIgnoreCase(e.getKey())) {
                List<String> values = e.getValue();
                if (!values.isEmpty()) {
                    String mediaType = values.get(0);
                    // TODO : use proper MediaType parsing
                    if (mediaType.contains("+")) {
                        mediaType = mediaType.replaceAll(".*[+]", "");
                    } else {
                        mediaType = mediaType.replaceAll(".*/", "");
                    }
                    if (mediaType.contains(";")) {
                        mediaType = mediaType.replaceAll(";.*", "");
                    }
                    requestHeaders.put(e.getKey(), Maps.of("contains", mediaType));
                }
            }
        }
        return requestHeaders.build();
    }

    // Small helper from swapping out guava.
    private abstract static class Maps {

        private Maps() {
        }

        private static <K, V> Map<K, V> of(K k1, V v1) {
            HashMap<K, V> map = new HashMap<>();
            map.put(k1, v1);
            return map;
        }

        private static <K, V> Builder<K, V> builder() {
            return new Builder<>();
        }

        private static class Builder<K, V> {

            private final Map<K, V> map;

            private Builder() {
                map = new HashMap<>();
            }

            private Builder<K, V> put(K k, V v) {
                map.put(k, v);
                return this;
            }

            private Map<K, V> build() {
                return map;
            }
        }
    }
}
