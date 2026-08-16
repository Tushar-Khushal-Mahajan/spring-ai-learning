package spring.spring_ai_learning.configs;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfigs {

  /*
   * Singleton chatClient object
   */
  @Bean
  ChatClient chatClient(ChatClient.Builder builder) {
    return builder
        .defaultSystem("Your are an helpful assistant that help users to their queries")
        .build();
  }
}
