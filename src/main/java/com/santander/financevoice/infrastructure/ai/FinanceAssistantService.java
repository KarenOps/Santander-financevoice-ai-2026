package com.santander.financevoice.infrastructure.ai;

import com.santander.financevoice.application.CreateTransactionUseCase;
import com.santander.financevoice.application.GetFinancialSummaryUseCase;
import com.santander.financevoice.application.GetMonthlySummaryUseCase;
import com.santander.financevoice.application.ListTransactionsUseCase;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class FinanceAssistantService {

    private final ChatClient chatClient;

    public FinanceAssistantService(
            ChatClient.Builder builder,
            CreateTransactionUseCase createTransactionUseCase,
            ListTransactionsUseCase listTransactionsUseCase,
            GetFinancialSummaryUseCase getFinancialSummaryUseCase,
            GetMonthlySummaryUseCase getMonthlySummaryUseCase,
            @Value("classpath:prompts/system-message.txt") Resource systemPrompt
    ) throws IOException {
        this.chatClient = builder
                .defaultSystem(systemPrompt.getContentAsString(StandardCharsets.UTF_8))
                .defaultTools(
                        createTransactionUseCase,
                        listTransactionsUseCase,
                        getFinancialSummaryUseCase,
                        getMonthlySummaryUseCase
                )
                .build();
    }

    public String ask(String userMessage) {
        if (userMessage == null || userMessage.isBlank()) {
            throw new IllegalArgumentException("A mensagem não pode estar vazia.");
        }

        return chatClient.prompt()
                .user(userMessage.trim())
                .call()
                .content();
    }
}
