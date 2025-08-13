package application.controller;

import java.util.List;
import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class IndexController {
    // private List<String> fruits = Arrays.asList("Maca", "Uva", "Banana", "Morango");
    private List<String> fruits = new ArrayList<String>();

    @GetMapping
    public List<String> home() {
        return fruits;
    }

    @PostMapping
    public List<String> insert(@RequestBody String fruit){
        fruits.add(fruit);
        return fruits;
    }


}