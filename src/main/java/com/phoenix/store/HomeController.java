package com.phoenix.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @Value("${app.index.name}")
    private String indexName;

    @RequestMapping("/")
    public String index(){
//        System.out.println("indexName: "+ indexName);
        return indexName;
    }
}
