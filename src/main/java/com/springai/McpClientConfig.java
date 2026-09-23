package com.springai;

import io.modelcontextprotocol.client.transport.HttpClientStreamableHttpTransport;
import org.jspecify.annotations.NonNull;
import org.springframework.ai.mcp.customizer.McpClientCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class McpClientConfig implements McpClientCustomizer<HttpClientStreamableHttpTransport.Builder> {

    @Value("${github.mcp.pat}")
    private String githubPat;

    @Override
    public void customize(@NonNull String name, HttpClientStreamableHttpTransport.@NonNull Builder componentBuilder) {
        if ("github".equals(name)) {
            componentBuilder.httpRequestCustomizer((reqBuilder, _, _, _, _) ->
                    reqBuilder.header("Authorization", "Bearer " + githubPat));
        }
    }
}
