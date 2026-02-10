package com.gg.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.gg.model.JobMatchAnalysis;

public interface IJobMatchRepository extends MongoRepository<JobMatchAnalysis, String> {

}
