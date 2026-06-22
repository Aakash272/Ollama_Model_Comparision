package com.Aakash.LLM.service;

import com.Aakash.LLM.model.LLM_Model;
import com.Aakash.LLM.model.Response;

public interface LLMService {
    // Asks a SINGLE specific model and returns its response
    Response ask(LLM_Model model, String prompt);
}
