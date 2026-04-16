package com.aashutosh.spring_data_jpa_ex;

import com.aashutosh.spring_data_jpa_ex.model.JobPost;
import com.aashutosh.spring_data_jpa_ex.repo.JobPostRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {

	 ApplicationContext context = SpringApplication.run(SpringDataJpaExApplication.class, args);

		JobPostRepo repo = context.getBean(JobPostRepo.class);

	    JobPost jpObj1 = context.getBean(JobPost.class);
		JobPost jpObj2 = context.getBean(JobPost.class);
		JobPost jpObj3 = context.getBean(JobPost.class);

		jpObj1.setPostId(20);
		jpObj1.setPostProfile("Java dev");
		jpObj1.setPostDesc("Experience with java tech stacks");
		jpObj1.setReqExperience(4);


		jpObj2.setPostId(30);
		jpObj2.setPostProfile("Java dev1");
		jpObj2.setPostDesc("Experience with java tech stacks1");
		jpObj2.setReqExperience(5);

		jpObj3.setPostId(40);
		jpObj3.setPostProfile("Java dev2 - update");
		jpObj3.setPostDesc("Experience with java tech stacks2");
		jpObj3.setReqExperience(6);


//		repo.save(jpObj2);
//		repo.save(jpObj3);

		// update - select first then update
//		repo.save(jpObj3);
//		repo.delete(jpObj3);  // select first then delete


		System.out.println(repo.findAll());

		Optional<JobPost> jp = repo.findById(40);
		System.out.println(jp.orElse(new JobPost()));

		List<JobPost> job = repo.findByPostProfile("Java dev2");
		System.out.println(job);

	}

}
