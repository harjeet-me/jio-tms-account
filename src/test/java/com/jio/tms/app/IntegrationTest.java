package com.jio.tms.app;

import com.jio.tms.app.config.AsyncSyncConfiguration;
import com.jio.tms.app.config.EmbeddedElasticsearch;
import com.jio.tms.app.config.EmbeddedMongo;
import com.jio.tms.app.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(classes = { Jiotms2026App.class, JacksonConfiguration.class, AsyncSyncConfiguration.class })
@EmbeddedMongo
@EmbeddedElasticsearch
public @interface IntegrationTest {
}
