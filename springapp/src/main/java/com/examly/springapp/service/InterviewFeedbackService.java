package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.InterviewFeedback;

public interface InterviewFeedbackService {

    InterviewFeedback addFeedback(InterviewFeedback feedback);

    List<InterviewFeedback> getAll();

    InterviewFeedback getById(int id);

    InterviewFeedback update(int id, InterviewFeedback feedback);

    List<InterviewFeedback> getByApplication(int applicationId);
}
