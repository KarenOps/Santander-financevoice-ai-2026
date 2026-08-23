package com.santander.financevoice.infrastructure.http;

import com.santander.financevoice.infrastructure.ai.FinanceAssistantService;
import com.santander.financevoice.infrastructure.ai.VoiceAssistantService;
import jakarta.validation.Valid;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/assistant")
public class AssistantController {

    private final FinanceAssistantService financeAssistantService;
    private final VoiceAssistantService voiceAssistantService;

    public AssistantController(
            FinanceAssistantService financeAssistantService,
            VoiceAssistantService voiceAssistantService
    ) {
        this.financeAssistantService = financeAssistantService;
        this.voiceAssistantService = voiceAssistantService;
    }

    @PostMapping("/text")
    public AssistantResponse text(@Valid @RequestBody AssistantRequest request) {
        return new AssistantResponse(financeAssistantService.ask(request.message()));
    }

    @PostMapping(
            value = "/audio",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = "audio/mp3"
    )
    public ResponseEntity<Resource> audio(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Envie um arquivo de áudio.");
        }

        var result = voiceAssistantService.process(file.getResource());
        var resource = new ByteArrayResource(result.audio());

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("audio/mp3"))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename("financevoice-response.mp3")
                                .build()
                                .toString()
                )
                .header("X-Transcription", sanitizeHeader(result.transcription()))
                .body(resource);
    }

    private String sanitizeHeader(String value) {
        return value.replace("\r", " ").replace("\n", " ");
    }
}
