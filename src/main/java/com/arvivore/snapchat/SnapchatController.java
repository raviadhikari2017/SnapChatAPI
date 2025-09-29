package com.arvivore.snapchat;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SnapchatController {

    @GetMapping("/")
    @ResponseBody
    public String getMethodName(@RequestParam String param) {
        return new String("<h1>SnapChat</h1>");
    }

}
