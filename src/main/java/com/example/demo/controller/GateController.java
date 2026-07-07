package com.example.demo.controller;

import com.example.demo.entity.GateLog;
import com.example.demo.service.GateControlService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gate")
public class GateController {

    private final GateControlService gateControlService;

    public GateController(GateControlService gateControlService) {
        this.gateControlService = gateControlService;
    }

    @PostMapping("/scan")
    @PreAuthorize("hasRole('GATE_CONTROLLER')")
    public ResponseEntity<GateLog.ScanResult> scan(@RequestParam String serialNumber,@RequestParam Long controllerId) {
        GateLog.ScanResult result = gateControlService.processEntry(serialNumber, controllerId);
        return ResponseEntity.ok(result);
    }
}
