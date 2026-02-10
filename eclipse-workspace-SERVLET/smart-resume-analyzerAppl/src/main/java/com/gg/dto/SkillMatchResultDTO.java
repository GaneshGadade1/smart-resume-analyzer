package com.gg.dto;

import java.util.List;
import java.util.Set;

public class SkillMatchResultDTO {

    private Set<String> matchedSkills;
    private Set<String> missingSkills;
    private int matchPercentage;
    private List<String> suggestions;

    public SkillMatchResultDTO(Set<String> matchedSkills,
                               Set<String> missingSkills,
                               int matchPercentage,
                               List<String> suggestions) {
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
        this.matchPercentage = matchPercentage;
        this.suggestions = suggestions;
    }

    public Set<String> getMatchedSkills() { return matchedSkills; }
    public Set<String> getMissingSkills() { return missingSkills; }
    public int getMatchPercentage() { return matchPercentage; }
    public List<String> getSuggestions() { return suggestions; }
}
