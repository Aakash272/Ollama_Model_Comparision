package com.Aakash.LLM.ServiceImple;

import com.Aakash.LLM.model.LLM_Model;
import com.Aakash.LLM.model.Response;
import com.Aakash.LLM.service.LLMService;
import com.Aakash.LLM.service.ModelComparisonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelComparisonServiceImple implements ModelComparisonService {

    // Uses LLMService to call each model one by one
    private final LLMService llmService;

    @Override
    public List<Response> compare(String prompt) {
        List<Response> responses = new ArrayList<>();

        for (LLM_Model model : LLM_Model.values()) {
            Response response = llmService.ask(model, prompt);
            responses.add(response);
        }

        return responses;
    }
}
