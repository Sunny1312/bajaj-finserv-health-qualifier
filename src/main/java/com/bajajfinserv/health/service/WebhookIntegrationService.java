package com.bajajfinserv.health.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bajajfinserv.health.dto.SolutionSubmissionRequest;
import com.bajajfinserv.health.dto.WebhookGenerationRequest;
import com.bajajfinserv.health.dto.WebhookGenerationResponse;

@Service
public class WebhookIntegrationService {

    private final RestTemplate restTemplate;
    private final SqlQueryService sqlQueryService;

    private static final String WEBHOOK_GENERATION_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String SOLUTION_SUBMISSION_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";

    @Autowired
    public WebhookIntegrationService(RestTemplate restTemplate, SqlQueryService sqlQueryService) {
        this.restTemplate = restTemplate;
        this.sqlQueryService = sqlQueryService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void initiateWebhookFlow() {
        try {
            System.out.println("Application started successfully. Initiating webhook generation process...");
            
            WebhookGenerationResponse webhookResponse = generateWebhook();
            
            if (webhookResponse != null && webhookResponse.getWebhook() != null && webhookResponse.getAccessToken() != null) {
                System.out.println("Webhook generated successfully");
                System.out.println("Webhook URL: " + webhookResponse.getWebhook());
                
                String finalSqlQuery = sqlQueryService.constructSqlQuery();
                
                boolean submissionSuccess = submitSolution(webhookResponse.getAccessToken(), finalSqlQuery);
                
                if (submissionSuccess) {
                    System.out.println("Solution submitted successfully to the webhook endpoint");
                } else {
                    System.err.println("Failed to submit solution to webhook endpoint");
                }
            } else {
                System.err.println("Webhook generation returned incomplete response");
            }
            
        } catch (Exception ex) {
            System.err.println("Error during webhook flow execution: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private WebhookGenerationResponse generateWebhook() {
        WebhookGenerationRequest requestPayload = new WebhookGenerationRequest();
        requestPayload.setName("Surya Sunanda Meesala");
        requestPayload.setRegNo("22BCE20515");
        requestPayload.setEmail("sunanda.22bce20515@vitapstudent.ac.in");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<WebhookGenerationRequest> requestEntity = new HttpEntity<>(requestPayload, headers);

        try {
            ResponseEntity<WebhookGenerationResponse> responseEntity = restTemplate.exchange(
                    WEBHOOK_GENERATION_URL,
                    HttpMethod.POST,
                    requestEntity,
                    WebhookGenerationResponse.class
            );

            if (responseEntity.getStatusCode() == HttpStatus.OK && responseEntity.getBody() != null) {
                return responseEntity.getBody();
            } else {
                System.err.println("Webhook generation failed with status: " + responseEntity.getStatusCode());
                return null;
            }
        } catch (Exception ex) {
            System.err.println("Exception during webhook generation: " + ex.getMessage());
            return null;
        }
    }

    private boolean submitSolution(String jwtToken, String sqlQuery) {
        SolutionSubmissionRequest submissionPayload = new SolutionSubmissionRequest();
        submissionPayload.setFinalQuery(sqlQuery);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", jwtToken);

        HttpEntity<SolutionSubmissionRequest> requestEntity = new HttpEntity<>(submissionPayload, headers);

        try {
            ResponseEntity<String> responseEntity = restTemplate.exchange(
                    SOLUTION_SUBMISSION_URL,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            if (responseEntity.getStatusCode().is2xxSuccessful()) {
                System.out.println("Submission response: " + responseEntity.getBody());
                return true;
            } else {
                System.err.println("Submission failed with status: " + responseEntity.getStatusCode());
                return false;
            }
        } catch (Exception ex) {
            System.err.println("Exception during solution submission: " + ex.getMessage());
            ex.printStackTrace();
            return false;
        }
    }
}