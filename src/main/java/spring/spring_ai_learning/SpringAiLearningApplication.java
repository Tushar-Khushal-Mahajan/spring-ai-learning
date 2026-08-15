package spring.spring_ai_learning;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiLearningApplication {

	ChatClient chatClient;

	public SpringAiLearningApplication(ChatClient chatClient) {
		this.chatClient = chatClient;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringAiLearningApplication.class, args);
	}

	@Bean
	CommandLineRunner testWithCompleteResponse() {
		return args -> {
			String response = chatClient
					.prompt("Hey my name is tushar explain the meaning of my name to me")
					.call()
					.content();
			System.out.println("AI RESPONSE: " + response);
		};
	}

	@Bean
	CommandLineRunner testWithStreamResponse() {
		return args -> {
			chatClient
					.prompt("give me the 500 words paragraph on cricket use headings, list, and tables")
					.stream()
					.content()
					.doOnNext(System.out::print)
					.blockLast();
		};
	}
}
