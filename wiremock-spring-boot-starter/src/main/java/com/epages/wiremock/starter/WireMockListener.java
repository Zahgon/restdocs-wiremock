package com.epages.wiremock.starter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.Ordered;
import org.springframework.test.context.MergedContextConfiguration;
import org.springframework.test.context.TestContext;
import org.springframework.test.context.support.AbstractTestExecutionListener;
import org.springframework.test.util.ReflectionTestUtils;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.common.ClasspathFileSource;
import com.github.tomakehurst.wiremock.standalone.JsonFileMappingsSource;

class WireMockListener extends AbstractTestExecutionListener implements Ordered {

    private WireMockTest wireMockAnnotation;

    @Override
    public void prepareTestInstance(TestContext testContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeTestClass(TestContext testContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeTestMethod(TestContext testContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterTestMethod(TestContext testContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterTestClass(TestContext testContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addPropertySourceProperties(TestContext testContext, String[] properties) {
        try {
            MergedContextConfiguration configuration = (MergedContextConfiguration) ReflectionTestUtils.getField(testContext, "mergedConfig");
            new MergedContextConfigurationProperties(configuration).add(properties);
        } catch (RuntimeException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new IllegalStateException(ex);
        }
    }

    static class MergedContextConfigurationProperties {

        private final MergedContextConfiguration configuration;

        MergedContextConfigurationProperties(MergedContextConfiguration configuration) {
            this.configuration = configuration;
        }

        void add(String[] properties, String... additional) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
