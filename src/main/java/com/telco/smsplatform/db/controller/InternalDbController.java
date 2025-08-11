package com.telco.smsplatform.db.controller;

import com.telco.smsplatform.db.service.InternalDbService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/db")
public class InternalDbController {

    private final InternalDbService internalDbService;

    public InternalDbController(InternalDbService internalDbService) {
        this.internalDbService = internalDbService;
    }
    
    // INSERT SEND MSG API
    @PostMapping("/sendmsg")
    public ResponseEntity<String> insertSendMsg(@RequestParam Long mobile,
                                                @RequestParam String message,
                                                @RequestParam Integer accountId) {
        internalDbService.insertSendMsg(mobile, message, accountId);
        return ResponseEntity.ok("Inserted into send_msg table");
    }
}
