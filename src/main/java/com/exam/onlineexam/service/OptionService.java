package com.exam.onlineexam.service;

import com.exam.onlineexam.entity.Option;
import com.exam.onlineexam.entity.Question;
import com.exam.onlineexam.repository.OptionRepository;
import com.exam.onlineexam.repository.QuestionRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OptionService {

    private final OptionRepository optionRepository;
    private final QuestionRepository questionRepository;

    public OptionService(
            OptionRepository optionRepository,
            QuestionRepository questionRepository) {

        this.optionRepository = optionRepository;
        this.questionRepository = questionRepository;
    }

    // Add option
    public Option addOption(Option option) {

        Long questionId = option.getQuestion().getId();

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new RuntimeException("Question not found"));

        option.setQuestion(question);

        return optionRepository.save(option);
    }

    // Get all options
    public List<Option> getAllOptions() {
        return optionRepository.findAll();
    }

    // Get options by question
    public List<Option> getOptionsByQuestion(Long questionId) {
        return optionRepository.findByQuestionId(questionId);
    }

    // Get option by ID
    public Option getOptionById(Long id) {
        return optionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Option not found"));
    }

    // Update option
    public Option updateOption(Long id, Option updatedOption) {

        Option option = getOptionById(id);

        option.setOptionLabel(updatedOption.getOptionLabel());
        option.setOptionText(updatedOption.getOptionText());
        option.setCorrectAnswer(updatedOption.isCorrectAnswer());

        return optionRepository.save(option);
    }

    // Delete option
    public void deleteOption(Long id) {

        Option option = getOptionById(id);

        optionRepository.delete(option);
    }
}