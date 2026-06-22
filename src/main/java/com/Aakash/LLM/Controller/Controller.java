package com.Aakash.LLM.Controller;

import com.Aakash.LLM.model.Request;
import com.Aakash.LLM.model.Response;
import com.Aakash.LLM.service.ModelComparisonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class Controller {

    private final ModelComparisonService comparisonService;

    @PostMapping("/compare")
    public List<Response> compare(@RequestBody Request request) {
        return comparisonService.compare(request.getPrompt());
    }

    @GetMapping("/health")
    public String health() {
        return "LLM Comparison API is running!";
    }
}