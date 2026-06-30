
package logging_middleware.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController {

    @GetMapping("/")
    public String home() {
        return "Logging Middleware Running";
    }

    @PostMapping("/log")
    public String log() {
        return "Log Received";
    }
}