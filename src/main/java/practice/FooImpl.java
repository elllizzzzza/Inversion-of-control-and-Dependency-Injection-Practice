package practice;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class FooImpl implements Foo{
    @Override
    public void doSomething() {
        System.out.println("Implementing Foo.");
    }
}
