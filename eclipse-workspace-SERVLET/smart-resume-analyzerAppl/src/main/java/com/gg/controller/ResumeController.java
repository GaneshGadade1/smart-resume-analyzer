package com.gg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gg.dto.ResumeAnalysisResultDTO;
import com.gg.dto.ResumeAnalyzeRequestDTO;
import com.gg.dto.SkillMatchResultDTO;
import com.gg.service.IResumeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
@Validated
public class ResumeController 
{

	 @Autowired
	    private IResumeService service;

	    // REQUIRED API
	    @PostMapping("/analyze-resume")
	    public ResumeAnalysisResultDTO analyzeResume(
	            @RequestBody ResumeAnalyzeRequestDTO request) 
	    {

	        return service.analyzeResume(request);
	    }

	    // REQUIRED API
	    @PostMapping("/compare-job-description")
	    public SkillMatchResultDTO compareJob(
	            @RequestParam String resumeSkills,
	            @RequestParam String jobSkills) 
	    {

	        return service.analyzeSkillMatch(resumeSkills, jobSkills);
	    }

	    // REQUIRED API
	    @GetMapping("/health")
	    public String health() {
	        return "Smart Resume Analyzer Backend is running";
	    }

}
