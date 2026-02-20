package io.marutsuki.services.llm;

import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import io.marutsuki.config.Environment;
import io.quarkus.runtime.util.StringUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GeminiLLMChatbot extends RemoteLLMChatbot {

    private String MODEL = "gemini-3-flash-preview";

    private final Client client = new Client();;

    @Inject
    private GeminiLLMChatbot() {
        String maybeModelName = Environment.GOOGLE_GENAI_MODAL.value();
        if (!StringUtil.isNullOrEmpty(maybeModelName)) {
            MODEL = maybeModelName;
        }
    }

    @Override
    protected String performSend(String message) {
        Content content = Content.fromParts(Part.fromText(message));
        GenerateContentResponse response = client.models.generateContent(MODEL, content, null);
        return response.text();
    }

}
