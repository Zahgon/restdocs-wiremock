package com.epages.wiremock.starter;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "wiremock")
public class WireMockProperties {

    /**
     * Port to bind WireMock server to. By default this is a dynamic port.
     */
    private int port;

    /**
     * Base directory on the classpath to look for json-stub mappings.
     */
    private String stubPath;

    /**
     * Enables the integration of WireMock in your tests.
     */
    private boolean enabled;

    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPort(int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStubPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStubPath(String stubPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnabled(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
