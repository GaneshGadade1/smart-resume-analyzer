package com.gg.service;

import java.util.List;

import com.gg.dto.ResumeAnalysisResultDTO;
import com.gg.dto.ResumeAnalyzeRequestDTO;
import com.gg.dto.SkillMatchResultDTO;

public interface IResumeService 
{
	 ResumeAnalysisResultDTO analyzeResume(ResumeAnalyzeRequestDTO request);

	    SkillMatchResultDTO analyzeSkillMatch(String resumeSkills, String jobSkills);
}
