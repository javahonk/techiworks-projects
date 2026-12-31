package hello;

import jakarta.ejb.Stateless;

@Stateless
public class Greeter {

    public String greet(String name) {
        return "Hello " + name + ", from the EJB module";
    }
}
