package com.Aakash.LLM.ServiceImple;

import com.Aakash.LLM.Cilent.client;
import com.Aakash.LLM.model.LLM_Model;
import com.Aakash.LLM.model.Response;
import com.Aakash.LLM.service.LLMService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LLMServiceIMple implements LLMService {

    private final client ollamaClient;

    @Override
    public Response ask(LLM_Model model, String prompt) {
        long start = System.currentTimeMillis();
        String answer = ollamaClient.callModel(model.modelName, prompt);
        long timeTaken = System.currentTimeMillis() - start;

        return new Response(model.modelName, model.modelSize, answer, timeTaken);
    }
}
