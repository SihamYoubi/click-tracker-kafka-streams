package net.siham.clickproducer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClickController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/click")
    public String sendClick(@RequestParam("userId") String userId) {
        kafkaTemplate.send("clicks", userId, "click");
        return "redirect:/";
    }
}
