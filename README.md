# LLM Comparison Tool

This is a Spring Boot application that allows you to compare responses from different Large Language Models (LLMs) including OpenAI's GPT, Anthropic's Claude, and Hugging Face models.

## Features

- Send the same prompt to multiple LLM providers
- Compare responses side by side
- Generate markdown reports of the comparisons
- Simple web interface for interaction
- API endpoints for programmatic access

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- API keys for the LLM services you want to use

## Configuration

1. Copy `src/main/resources/application.properties` to `src/main/resources/application-local.properties`
2. Update the API keys in the properties file:
   ```properties
   # OpenAI Configuration
   openai.api.key=your-openai-api-key
   
   # Anthropic Configuration
   anthropic.api.key=your-anthropic-api-key
   
   # Hugging Face Configuration
   huggingface.api.key=your-huggingface-api-key
   ```

3. Optionally, you can configure the models and other parameters in the properties file.

## Running the Application

### Using Maven

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

The application will start on http://localhost:8080

### Using the Executable JAR

1. Build the project:
   ```bash
   mvn clean package
   ```

2. Run the JAR file:
   ```bash
   java -jar target/llms-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
   ```

## Using the Application

1. Open http://localhost:8080 in your web browser
2. Enter your prompt in the text area
3. Click "Compare LLM Responses"
4. View the responses from each LLM provider

## API Endpoints

### Compare LLM Responses

```
POST /api/llm/compare?prompt=Your+prompt+here
```

### List Available Providers

```
GET /api/llm/providers
```

## Report Generation

Reports are automatically generated in Markdown format and saved to the `./reports` directory by default. You can configure the output directory in the properties file.

## Built With

- [Spring Boot](https://spring.io/projects/spring-boot)
- [OpenAI Java Client](https://github.com/TheoKanning/openai-java)
- [Anthropic Java SDK](https://github.com/anthropics/anthropic-sdk-java)
- [Hugging Face Inference API](https://huggingface.co/inference-api)
- [Bootstrap](https://getbootstrap.com/)

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
