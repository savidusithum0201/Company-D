package com.companyd.feedback.service;

import com.companyd.feedback.model.Response;
import com.companyd.feedback.repository.ResponseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResponseService {

    private final ResponseRepository responseRepository;

    // Constructor
    public ResponseService(ResponseRepository responseRepository) {
        this.responseRepository = responseRepository;
    }

    // Get all responses
    public List<Response> getAllResponses() {
        return responseRepository.findAll();
    }

    // Get response by ID
    public Optional<Response> getResponseById(Long id) {
        return responseRepository.findById(id);
    }

    // Save a response
    public Response saveResponse(Response response) {
        return responseRepository.save(response);
    }

    // Delete a response
    public void deleteResponse(Long id) {
        responseRepository.deleteById(id);
    }
}
