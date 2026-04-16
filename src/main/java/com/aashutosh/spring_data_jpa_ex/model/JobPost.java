package com.aashutosh.spring_data_jpa_ex.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
@Entity
public class JobPost {

    @Id
    private int postId;
    private String postProfile;
    private String postDesc;
    private Integer reqExperience;
//    private List<String> postTechStack;


    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public String getPostProfile() {
        return postProfile;
    }

    public void setPostProfile(String postProfile) {
        this.postProfile = postProfile;
    }

    public String getPostDesc() {
        return postDesc;
    }

    public void setPostDesc(String postDesc) {
        this.postDesc = postDesc;
    }

    public Integer getReqExperience() {
        return reqExperience;
    }

    public void setReqExperience(Integer reqExperience) {
        this.reqExperience = reqExperience;
    }

    @Override
    public String toString() {
        return "JobPost{" +
                "postId=" + postId +
                ", postProfile='" + postProfile + '\'' +
                ", postDesc='" + postDesc + '\'' +
                ", reqExperience=" + reqExperience +
                '}';
    }


    //    public List<String> getPostTechStack() {
//        return postTechStack;
//    }
//
//    public void setPostTechStack(List<String> postTechStack) {
//        this.postTechStack = postTechStack;
//    }

//    @Override
//    public String toString() {
//        return "JobPost{" +
//                "postId=" + postId +
//                ", postProfile='" + postProfile + '\'' +
//                ", postDesc='" + postDesc + '\'' +
//                ", reqExperience=" + reqExperience +
//                ", postTechStack=" + postTechStack +
//                '}';
//    }

//
//    @Override
//    public String toString() {
//        return "JobPost{" +
//                "postId=" + postId +
//                ", postProfile='" + postProfile + '\'' +
//                ", postDesc='" + postDesc + '\'' +
//                ", reqExperience=" + reqExperience +
//                '}';
//    }
}
