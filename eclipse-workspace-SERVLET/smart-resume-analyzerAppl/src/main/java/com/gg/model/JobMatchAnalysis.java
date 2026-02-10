package com.gg.model;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "job_match_analysis")
public class JobMatchAnalysis {

    @Id
    private String id;

    private Set<String> matchedSkills;
    private Set<String> missingSkills;
    private int matchPercentage;

    private String resumeSkills;
    private String jobSkills;

    private LocalDateTime createdAt = LocalDateTime.now();

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Set<String> getMatchedSkills() {
		return matchedSkills;
	}

	public void setMatchedSkills(Set<String> matchedSkills) {
		this.matchedSkills = matchedSkills;
	}

	public Set<String> getMissingSkills() {
		return missingSkills;
	}

	public void setMissingSkills(Set<String> missingSkills) {
		this.missingSkills = missingSkills;
	}

	public int getMatchPercentage() {
		return matchPercentage;
	}

	public void setMatchPercentage(int matchPercentage) 
	{
		this.matchPercentage = matchPercentage;
	}

	public String getResumeSkills() {
		return resumeSkills;
	}

	public void setResumeSkills(String resumeSkills) {
		this.resumeSkills = resumeSkills;
	}

	public String getJobSkills() {
		return jobSkills;
	}

	public void setJobSkills(String jobSkills) {
		this.jobSkills = jobSkills;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
