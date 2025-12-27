package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.model.JobApplication;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.InterviewFeedbackRepository;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {

    @Autowired
    private InterviewFeedbackRepository repo;

    @Override
    public InterviewFeedback addFeedback(InterviewFeedback feedback) {

        if (feedback.getJobApplication() != null &&
            feedback.getJobApplication().getApplicationId() > 0) {

            JobApplication app = new JobApplication();
            app.setApplicationId(feedback.getJobApplication().getApplicationId());
            feedback.setJobApplication(app);
        }

        if (feedback.getUser() != null &&
            feedback.getUser().getUserId() > 0) {

            User user = new User();
            user.setUserId(feedback.getUser().getUserId());
            feedback.setUser(user);
        }

        return repo.save(feedback);
    }

    @Override
    public List<InterviewFeedback> getAll() {
        return repo.findAll();
    }

    @Override
    public InterviewFeedback getById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public InterviewFeedback update(int id, InterviewFeedback feedback) {
        InterviewFeedback existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setContent(feedback.getContent());
        existing.setIsInternal(feedback.getIsInternal());
        existing.setInterviewRound(feedback.getInterviewRound());

        return repo.save(existing);
    }

    @Override
    public List<InterviewFeedback> getByApplication(int applicationId) {
        return repo.findByJobApplication_ApplicationId(applicationId);
    }
}
