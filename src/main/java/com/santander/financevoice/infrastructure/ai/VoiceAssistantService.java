package com.santander.financevoice.infrastructure.ai;

import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class VoiceAssistantService {

    private final TranscriptionModel transcriptionModel;
    private final TextToSpeechModel textToSpeechModel;
    private final FinanceAssistantService financeAssistantService;

    public VoiceAssistantService(
            TranscriptionModel transcriptionModel,
            TextToSpeechModel textToSpeechModel,
            FinanceAssistantService financeAssistantService
    ) {
        this.transcriptionModel = transcriptionModel;
        this.textToSpeechModel = textToSpeechModel;
        this.financeAssistantService = financeAssistantService;
    }

    public VoiceResult process(Resource audioResource) {
        var transcription = transcriptionModel.transcribe(audioResource);
        var response = financeAssistantService.ask(transcription);
        var audio = textToSpeechModel.call(response);

        return new VoiceResult(transcription, response, audio);
    }

    public record VoiceResult(String transcription, String response, byte[] audio) {
    }
}
