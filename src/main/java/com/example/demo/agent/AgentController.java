package com.example.demo.agent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    @Autowired
    private DataAgent dataAgent;

    @PostMapping("/query")
    public ResponseEntity<AgentResponse> queryData(@RequestBody QueryRequest request) {
        try {
            String answer = dataAgent.askQuestion(request.getQuestion());
            return ResponseEntity.ok(new AgentResponse(true, answer));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new AgentResponse(false, "Error: " + e.getMessage()));
        }
    }

    public static class QueryRequest {
        private String question;

        public QueryRequest() {}
        
        public QueryRequest(String question) {
            this.question = question;
        }

        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }
    }

    public static class AgentResponse {
        private boolean success;
        private String response;

        public AgentResponse() {}

        public AgentResponse(boolean success, String response) {
            this.success = success;
            this.response = response;
        }

        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }

        public String getResponse() {
            return response;
        }

        public void setResponse(String response) {
            this.response = response;
        }
    }
}
