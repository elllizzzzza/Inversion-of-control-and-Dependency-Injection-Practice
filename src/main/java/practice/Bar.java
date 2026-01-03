package practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Bar {

//    @Autowired
    private final Foo foo;

    @Autowired
    private FooImpl fooImpl;

    @Autowired
    public Bar(Foo foo) {
        this.foo = foo;
    }
}
