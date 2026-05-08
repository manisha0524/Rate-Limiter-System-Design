package system.design.ratelimiter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import system.design.ratelimiter.service.RateLimitService;

@RestController
@RequestMapping("/api")
public class RateLimitController {

    @Autowired
    RateLimitService rateLimitService;

    @GetMapping("/allow")
    public String allowRequest(@RequestParam String userId) {
        boolean isAllowed = rateLimitService.allowRequest(userId);
        if(isAllowed) {
            return "Request Allowed";
        }
        return "Rate Limit Exceeded";
    }
}
