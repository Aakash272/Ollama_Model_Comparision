package com.Aakash.LLM.model;



import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Response {
    private String model;
    private String modelSize;
    private String response;
    private long timeTaken;
}
