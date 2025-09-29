package com.arvivore.snapchat;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SnapchatController {

    @GetMapping("/now")
    @ResponseBody
    public Map<String, Object> getNow() {
        Map<String, Object> response = new HashMap<>();
        response.put("now", Instant.now().toString());
        return response;
    }

    @GetMapping("/")
    @ResponseBody
    public String getIndex() {
        return "<h1 style='color: teal'>Site Under Development</h1><a href='/swagger-ui.html'>Visit Swagger</a>";
    }

}
