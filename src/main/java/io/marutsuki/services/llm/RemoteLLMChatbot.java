package io.marutsuki.services.llm;

import java.util.function.Function;

public abstract class RemoteLLMChatbot {
    public final Responder send(String message) {
        var response = performSend(message);

        return new Responder(response, this::send);
    }

    protected abstract String performSend(String message);

    public record Responder(String message, Function<String, Responder> respond) { }
}
