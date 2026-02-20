package io.marutsuki.config;

import jakarta.inject.Singleton;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Function;

// This is way too overengineered but i had fun :) thats all that matters!
@Slf4j
@Singleton
public final class Environment {
    private static final Logger log = LoggerFactory.getLogger(Environment.class);

    public static final EnvironmentVariable<String> GOOGLE_GENAI_MODAL
            = new EnvironmentVariable<>(SupportedType.STRING, "GOOGLE_GENAI_MODAL", "", BehaviourOnUndefined.SWALLOW);

    public record EnvironmentVariable<T>(SupportedType<T> type, String key, T value, BehaviourOnUndefined behaviour) {
         public EnvironmentVariable {
            var strValue = System.getenv(key);
            if (strValue == null)
                behaviour.onUndefined(key);

            value = type.parser.apply(strValue);
        }
    }

    private record SupportedType<T>(Class<T> type, Parser<T> parser) {
        private static final SupportedType<String> STRING = new SupportedType<>(String.class, String::valueOf);
        private static final SupportedType<Integer> INTEGER = new SupportedType<>(Integer.class, Integer::valueOf);
        private static final SupportedType<Double> DOUBLE = new SupportedType<>(Double.class, Double::valueOf);
        private static final SupportedType<Boolean> BOOLEAN = new SupportedType<>(Boolean.class, Boolean::valueOf);
    }

    @FunctionalInterface
    private interface BehaviourOnUndefined {
        void onUndefined(String key);

        BehaviourOnUndefined ABORT = (key) -> {
            log.error("CRITICAL: Environment variable [{}] needs to be defined for this application to run", key);
            System.exit(1);
        };

        BehaviourOnUndefined SWALLOW = (key) -> {
            log.warn("Environment variable [{}] was not defined", key);
        };
    }

    @FunctionalInterface
    private interface Parser<T> extends Function<String, T> { }
}
