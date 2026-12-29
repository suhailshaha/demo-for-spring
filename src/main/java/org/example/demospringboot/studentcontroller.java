package org.example.demospringboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("*/api/student")
public class studentcontroller {
    @GetMapping("/test")
    public String test(){
        return "student api working";
    }
}
