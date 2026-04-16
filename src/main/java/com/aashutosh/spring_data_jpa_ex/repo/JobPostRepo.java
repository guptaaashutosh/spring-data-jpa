package com.aashutosh.spring_data_jpa_ex.repo;

import com.aashutosh.spring_data_jpa_ex.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobPostRepo extends JpaRepository<JobPost, Integer> {

    // JPQL ( JPA Query Language )
    // for custom query annotation
    @Query("select j from JobPost j where j.postProfile = ?1")
    List<JobPost> findByPostProfile(String postProfile);

}
