package tiagoribeine.com.github.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greeting")

public class GreetingController {

    @GetMapping
    public String sayHelloDefault(){
        return "Hello, world!";
    }

    @GetMapping("/{name}")
    public String sayHello(@PathVariable("name") String name){
            return "Hello, " + name + "!";
    }
}
