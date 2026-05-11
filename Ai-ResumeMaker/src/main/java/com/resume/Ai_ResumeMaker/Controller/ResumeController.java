package com.resume.Ai_ResumeMaker.Controller;

import com.resume.Ai_ResumeMaker.service.ResumeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/resume")
public class ResumeController {
    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping("/generate")
    public ResponseEntity<Map<String, Object>> getResumeData(
            @RequestBody ResumeRequest resumeRequest
    ) throws IOException {
        String response = resumeService.generateResume(resumeRequest.userDescription());
        Map<String, Object> parsedResponse = com.resume.Ai_ResumeMaker.service.ResumeServiceImpl.parseMultipleResponses(response);
        return new ResponseEntity<>(parsedResponse, HttpStatus.OK);
    }
}
