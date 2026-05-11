package com.resume.Ai_ResumeMaker;

import com.resume.Ai_ResumeMaker.service.ResumeService;
import com.resume.Ai_ResumeMaker.service.ResumeServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.Map;

@SpringBootTest
class AiResumeMakerApplicationTests {

    private ResumeService resumeService;

    @Test
    void contextLoads() throws IOException {

        resumeService.generateResume("I am durgesh tiwari with 2 year of java exp .");
    }
}
