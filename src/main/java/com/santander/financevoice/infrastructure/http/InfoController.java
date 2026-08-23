package com.santander.financevoice.infrastructure.http;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class InfoController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "application", "Santander FinanceVoice AI 2026",
                "status", "online",
                "docs", "Consulte o README.md para exemplos de uso"
        );
    }
}
