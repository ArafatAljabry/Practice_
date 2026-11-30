package LABHelloBanking;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(name = "/banking",  produces = "application/json;charset=utf-8")
public class BankingController {

    @GetMapping("/hello")
    public HBResponse hello() {
        return new HBResponse("Welcome to Hello Banking API!");
    }

    @PostMapping("/hello")
    public HBResponse helloWithName(@RequestBody String name) {
        return new HBResponse("Hello, " + name + " Welcome to Hello Banking API!");
    }
}
