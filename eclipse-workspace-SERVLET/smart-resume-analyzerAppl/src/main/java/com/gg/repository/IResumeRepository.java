package com.gg.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.gg.model.ResumeAnalysis;


public interface IResumeRepository extends MongoRepository<ResumeAnalysis, String>
{

}
