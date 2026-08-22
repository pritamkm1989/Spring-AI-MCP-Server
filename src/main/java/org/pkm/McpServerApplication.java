package org.pkm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.pkm.mcp.ProductTools2;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;

@SpringBootApplication
public class McpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpServerApplication.class, args);
	}

	@Bean
	public MethodToolCallbackProvider productTools(ProductTools2 productTools) {
		return MethodToolCallbackProvider.builder().toolObjects(productTools).build();
	}
}
