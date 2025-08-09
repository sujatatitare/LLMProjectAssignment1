package humancloud.llms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.example.llms.config.AnthropicConfig;
import com.example.llms.config.HuggingFaceConfig;
import com.example.llms.config.OpenAIConfig;
import com.example.llms.config.ReportConfig;

@SpringBootApplication
@EnableConfigurationProperties({
    OpenAIConfig.class,
    AnthropicConfig.class,
    HuggingFaceConfig.class,
    ReportConfig.class
})
public class LlmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(LlmsApplication.class, args);
    }
}
