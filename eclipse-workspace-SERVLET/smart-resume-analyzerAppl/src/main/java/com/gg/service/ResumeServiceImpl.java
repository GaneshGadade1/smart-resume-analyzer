package com.gg.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gg.dto.*;
import com.gg.model.JobMatchAnalysis;
import com.gg.model.ResumeAnalysis;
import com.gg.repository.IJobMatchRepository;
import com.gg.repository.IResumeAnalysisRepository;

@Service
public class ResumeServiceImpl implements IResumeService 
{

    private static final String[] KNOWN_SKILLS = 
    	{
        "java","spring","react","nodejs","mongodb",
        "mysql","aws","docker","python","php"
    };
    @Autowired
    private IJobMatchRepository repo;
    
    @Autowired
    private IResumeAnalysisRepository resumeAnalysisRepository;

    // ================= ANALYZE RESUME =================
    @Override
    public ResumeAnalysisResultDTO analyzeResume(ResumeAnalyzeRequestDTO request) 
    {

        // ---- your existing logic ----
        Set<String> skills = extractSkills(request.getResumeText());
        String experience = extractExperience(request.getResumeText());
        String education = extractEducation(request.getResumeText());
        List<String> projects = extractProjects(request.getResumeText());
        int atsScore = calculateATSScore(skills, experience, education);
        List<String> suggestions = generateSuggestions(
                skills, experience, education, atsScore
        );

        // ----  CREATE ENTITY ----
        ResumeAnalysis entity = new ResumeAnalysis();
        entity.setSkills(skills);
        entity.setExperience(experience);
        entity.setEducation(education);
        entity.setProjects(projects);
        entity.setAtsScore(atsScore);
        entity.setSuggestions(suggestions);

        // ----  SAVE TO MONGODB ----
        resumeAnalysisRepository.save(entity);

        // ---- return DTO ----
        ResumeAnalysisResultDTO dto = new ResumeAnalysisResultDTO();
        dto.setSkills(skills);
        dto.setExperience(experience);
        dto.setEducation(education);
        dto.setProjects(projects);
        dto.setAtsScore(atsScore);
        dto.setSuggestions(suggestions);

        return dto;
    }


    // ================= SKILL MATCH =================
    @Override
    public SkillMatchResultDTO analyzeSkillMatch(String resumeSkills, String jobSkills) 
    {

        Set<String> resumeSet = Arrays.stream(resumeSkills.split(","))
                .map(String::trim).map(String::toLowerCase)
                .collect(Collectors.toSet());

        Set<String> jobSet = Arrays.stream(jobSkills.split(","))
                .map(String::trim).map(String::toLowerCase)
                .collect(Collectors.toSet());

        Set<String> matched = new HashSet<>(resumeSet);
        matched.retainAll(jobSet);

        Set<String> missing = new HashSet<>(jobSet);
        missing.removeAll(resumeSet);

        int matchPercentage = (matched.size() * 100) / jobSet.size();

        // ✅ SAVE TO DATABASE
        JobMatchAnalysis entity = new JobMatchAnalysis();
        entity.setMatchedSkills(matched);
        entity.setMissingSkills(missing);
        entity.setMatchPercentage(matchPercentage);
        entity.setResumeSkills(resumeSkills);
        entity.setJobSkills(jobSkills);

        repo.save(entity);

        return new SkillMatchResultDTO(
                matched,
                missing,
                matchPercentage,
                List.of("Missing skills: " + String.join(", ", missing))
        );
    }

    // ================= HELPERS =================
    private Set<String> extractSkills(String text) 
    {
        Set<String> skills = new HashSet<>();
        for (String skill : KNOWN_SKILLS) 
        {
            if (text.contains(skill)) skills.add(skill);
        }
        return skills;
    }

    private String extractExperience(String text) 
    {
        return text.contains("year") ?
                "Experience mentioned in resume" :
                "Experience not clearly specified";
    }

    private String extractEducation(String text) 
    {
        if (text.contains("b.tech") || text.contains("be")) return "Bachelor Degree";
        if (text.contains("mca") || text.contains("m.tech")) return "Master Degree";
        return "Education not clearly specified";
    }

    private List<String> extractProjects(String text) 
    {
        return text.contains("project") ?
                List.of("Project details mentioned") :
                List.of();
    }

    private int calculateATSScore(Set<String> skills,
                                  String experience,
                                  String education) 
    {

        int score = skills.size() * 10;
        if (!experience.contains("not")) score += 20;
        if (!education.contains("not")) score += 20;

        return Math.min(score, 100);
    }

    private List<String> generateSuggestions(Set<String> skills,
                                             String experience,
                                             String education,
                                             int score) 
    {

        List<String> suggestions = new ArrayList<>();

        if (skills.size() < 5)
            suggestions.add("Add more relevant technical skills.");

        if (experience.contains("not"))
            suggestions.add("Include experience details.");

        if (education.contains("not"))
            suggestions.add("Mention education details.");

        if (score < 60)
            suggestions.add("Overall ATS score is low. Improve resume content.");

        return suggestions;
    }
    
    
    
    
    
}
