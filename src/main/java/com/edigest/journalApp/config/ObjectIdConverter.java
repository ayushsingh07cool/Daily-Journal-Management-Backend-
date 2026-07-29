package com.edigest.journalApp.config;

import org.bson.types.ObjectId;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Spring MVC has no built-in Converter<String, ObjectId>. Without this bean,
 * every @PathVariable ObjectId (e.g. GET/PUT/DELETE /journal/id/{myId})
 * fails argument resolution with:
 *   "Failed to convert value of type 'java.lang.String' to required type
 *    'org.bson.types.ObjectId'"
 * before the controller method body ever runs.
 *
 * Being a @Component implementing Converter<S, T>, Spring Boot's
 * WebMvcAutoConfiguration picks this up automatically — no extra
 * WebMvcConfigurer wiring needed.
 */
@Component
public class ObjectIdConverter implements Converter<String, ObjectId> {

    @Override
    public ObjectId convert(String source) {
        if (!ObjectId.isValid(source)) {
            throw new IllegalArgumentException("Invalid journal entry id: " + source);
        }
        return new ObjectId(source);
    }
}

