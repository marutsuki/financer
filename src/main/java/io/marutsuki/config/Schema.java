package io.marutsuki.config;

import io.marutsuki.config.qualifiers.Westpac;
import jakarta.enterprise.util.AnnotationLiteral;

import java.lang.annotation.Annotation;

public enum Schema {
    WESTPAC(Westpac.class);

    private final Class<? extends Annotation> qualifier;
    private final AnnotationLiteral<?> literal;

    public Class<? extends Annotation> qualifier() {
        return qualifier;
    }

    public AnnotationLiteral<?> literal() {
        return literal;
    }

    Schema(Class<? extends Annotation> qualifier) {
        this.qualifier = qualifier;
        this.literal = new AnnotationLiteral<>() {
            @Override
            public Class<? extends Annotation> annotationType() {
                return qualifier;
            }
        };
    }
}
