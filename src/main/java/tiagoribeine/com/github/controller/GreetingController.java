package tiagoribeine.com.github.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tiagoribeine.com.github.model.GreetingModel;

@RestController
@RequestMapping("/greeting")

public class GreetingController {

    @GetMapping
    public GreetingModel sayHelloDefault(){
        GreetingModel greeting = new GreetingModel();
        greeting.setMessage("Hello, world!");
        return greeting;
    }

    @GetMapping("/{name}")
    public GreetingModel sayHello(@PathVariable("name") String name){
        GreetingModel greeting = new GreetingModel();
        greeting.setMessage( "Hello, " + name + "!");
        return greeting;
    }


}
