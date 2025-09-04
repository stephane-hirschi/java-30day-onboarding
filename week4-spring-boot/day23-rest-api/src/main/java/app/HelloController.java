package app;
import org.springframework.web.bind.annotation.*;
record Greeting(String message) {}
@RestController
class HelloController {
    @GetMapping("/hello")
    Greeting hello(@RequestParam(defaultValue="world") String name) {
        return new Greeting("Hello, " + name);
    }
}
