package br.com.springnaaws.controllers;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class TestLogController {

    private Logger logger = LoggerFactory.getLogger(TestLogController.class.getName());

    @GetMapping("/test")
    public String testLogger(){
        logger.info("Info log");
        logger.warn("Warn log");
        logger.debug("Debug log");
        logger.error("Error lgo");
        return "Log activate";
    }

}
