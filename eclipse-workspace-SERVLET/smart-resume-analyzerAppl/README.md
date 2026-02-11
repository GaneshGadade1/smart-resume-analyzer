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

	{"matchedSkills": ["java", "spring"],"missingSkills": ["aws"],"matchPercentage": 66,"suggestions": ["Missing skills: aws"]}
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
	
--------------------------------------------------------------------------------------------------------------------

ATS SCORING EXPLANATION

	ATS score is calculated using rule-based logic. Each detected skill contributes to the score. Experience and education sections add additional weight. Resume completeness improves the score, and the final ATS score is capped at 100.

---------------------------------------------------------------------------------------------------------------------

SAMPLE REQUEST & RESPONSE

	{"resumeText": "Java developer with 3 years experience. Worked on Spring Boot project."}

Sample Response

	{"skills": ["java", "spring"],"experience": "Experience mentioned in resume","education": "Education not clearly specified","projects": ["Project details mentioned"],"atsScore": 70,"suggestions": []
	}
	
--------------------------------------------------------------------------------------------------

ARCHITECTURE EXPLANATION

The application follows a layered backend architecture using Controller, Service, and Repository layers. REST APIs handle resume analysis and job comparison requests. Business logic is implemented in the service layer using rule-based processing. MongoDB is used for optional persistence of analyzed resume data. The design focuses on simplicity, clarity, and extensibility. With more time, NLP and AI-based resume analysis could be integrated.

-----------------------------------------------------------------------------------------------------------------------

UI

A clean modern UI is included to test the backend.

Features:

	Resume input textarea

	Analyze button

	ATS score display

	Skill tags

	Suggestions list

	Clean professional layout
