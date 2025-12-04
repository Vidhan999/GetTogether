package com.example.hangout.serviceImpl;

import com.example.hangout.model.Interest;
import com.example.hangout.repository.InterestRepository;
import com.example.hangout.service.InterestService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class InterestServiceImpl implements InterestService {
        private final InterestRepository interestRepository;

        public InterestServiceImpl(InterestRepository interestRepository) {
                this.interestRepository = interestRepository;
        }

        @Override
        public Interest createInterest(Interest interest) {
                return interestRepository.save(interest);
        }

        @Override
        public List<Interest> getAllInterests() {
                return interestRepository.findAll();
        }



                @Override
                public Interest updateInterest(Long id, Interest updatedInterest) {
                        Interest interest = interestRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Interest not found"));

                        interest.setName(updatedInterest.getName());
                        return interestRepository.save(interest);
                }

                @Override
                public Interest getInterestById(Long id) {
                        return interestRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Interest not found"));
                }


                @Override
                public String deleteInterest(Long id) {
                        Interest interest = interestRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Interest not found"));

                        interestRepository.delete(interest);
                        return "Interest deleted successfully!";
                }


}
