package com.gg.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "resume_analysis")
public class ResumeAnalysis {

    @Id
    private String id;
    private Set<String> skills;
    private String experience;
    private String education;
    private List<String> projects;
    private int atsScore;
    private List<String> suggestions;
    private LocalDateTime createdAt = LocalDateTime.now();
	public String getId() {
		return id;
	}
	public void setId(String id) 
	{
		this.id = id;
	}
	public Set<String> getSkills() 
	{
		return skills;
	}
	public void setSkills(Set<String> skills) {
		this.skills = skills;
	}
	public String getExperience() {
		return experience;
	}
	public void setExperience(String experience) {
		this.experience = experience;
	}
	public String getEducation() {
		return education;
	}
	public void setEducation(String education) {
		this.education = education;
	}
	public List<String> getProjects() {
		return projects;
	}
	public void setProjects(List<String> projects) {
		this.projects = projects;
	}
	public int getAtsScore() {
		return atsScore;
	}
	public void setAtsScore(int atsScore) {
		this.atsScore = atsScore;
	}
	public List<String> getSuggestions() {
		return suggestions;
	}
	public void setSuggestions(List<String> suggestions) {
		this.suggestions = suggestions;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

    // getters & setters
}
