package com.Aakash.LLM.service;

import com.Aakash.LLM.model.Response;

import java.util.List;

public interface ModelComparisonService {
    List<Response> compare(String prompt);
}
