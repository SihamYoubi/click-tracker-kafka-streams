package net.siham.clickrestconsumer;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/clicks")
public class ClickController {

    private final ClickCountService clickCountService;

    public ClickController(ClickCountService clickCountService) {
        this.clickCountService = clickCountService;
    }

    @GetMapping("/count")
    public Map<String, Long> getClickCounts() {
        return clickCountService.getAllCounts();
    }

}
