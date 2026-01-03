package practice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FooConfig {

    @Bean
    public Foo fooAsInterface() {
        return new FooImpl();
    }

    @Bean
    public FooImpl fooAsImplementation() {
        return new FooImpl();
    }
}
