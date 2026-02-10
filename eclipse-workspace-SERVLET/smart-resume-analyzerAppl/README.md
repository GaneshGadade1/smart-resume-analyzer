# Smart Resume Analyzer – Backend Service

## Project Overview
Smart Resume Analyzer is a backend-only REST API that analyzes resume content and provides insights such as extracted skills, ATS score, skill match percentage, and improvement suggestions. The system simulates a real-world backend service used in recruitment and HR platforms.

## Tech Stack
- Java 21
- Spring Boot 3
- MongoDB
- Spring Data MongoDB
- RESTful APIs
- Postman (for testing)

## Features
- Resume parsing (skills, experience, education, projects)
- ATS score calculation (0–100)
- Job description skill comparison
- Improvement suggestions
- MongoDB persistence (optional but implemented)

## API Endpoints

### POST /api/analyze-resume
Analyzes resume content and returns extracted details.
------------------------------------------------------------------------------------------------
**Request**
```json
{
  "resumeText": "Java developer with 3 years experience. Skilled in Java, Spring Boot, MongoDB."
}

**Response

{
  "skills": ["java", "spring", "mongodb"],
  "experience": "Experience mentioned in resume",
  "education": "Education not clearly specified",
  "projects": ["Project details mentioned"],
  "atsScore": 80,
  "suggestions": []
}
--------------------------------------------------------------------------------------------------------------

**POST /api/compare-job-description

Compares resume skills with job-required skills.

Request (Query Params)

resumeSkills=Java,Spring
jobSkills=Java,Spring,AWS

**Response

{
  "matchedSkills": ["java", "spring"],
  "missingSkills": ["aws"],
  "matchPercentage": 66,
  "suggestions": ["Missing skills: aws"]
}
-----------------------------------------------------------------------------------------------------------------

**GET /api/health

Checks backend health status.

	ATS Scoring Logic

	Skills count contributes to the score

	Experience and education add additional weight

	Resume completeness affects final score

	Score is capped at 100

	Error Handling

	

Future Improvements

	NLP-based resume parsing

	AI-driven skill relevance scoring

	Role-based ATS scoring

