package spring.spring_ai_learning;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiLearningApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiLearningApplication.class, args);
	}

	@Bean
	CommandLineRunner testWithCompleteResponse(ChatClient.Builder builder) {
		return args -> {
			ChatClient chatClient = builder.build();

			String response = chatClient
					.prompt("Hey my name is tushar explain the meaning of my name to me")
					.call()
					.content();
			System.out.println("AI RESPONSE: " + response);
		};
	}

	@Bean
	CommandLineRunner testWithStreamResponse(ChatClient.Builder builder) {
		return args -> {

			ChatClient chatClient = builder.build();

			chatClient
					.prompt("give me the 500 words paragraph on cricket use headings, list, and tables")
					.stream()
					.content()
					.doOnNext(System.out::print)
					.blockLast();
		};
	}

}
