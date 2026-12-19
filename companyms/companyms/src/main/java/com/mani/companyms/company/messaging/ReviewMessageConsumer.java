package com.mani.companyms.company.messaging;

import com.mani.companyms.company.CompanyService;
import com.mani.companyms.company.dto.ReviewMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ReviewMessageConsumer {
    private final CompanyService companyService;      //As we are receiving the AvgRating information for a company, we need to update it against that company; So we need CompanyService instance

    public ReviewMessageConsumer(CompanyService companyService) {
        this.companyService = companyService;
    }

    @RabbitListener(queues = "companyRatingQueue")                 //@RabbitListener as we are listening to the particular queue
    public void consumeMessage(ReviewMessage reviewMessage){       //& queue has ReviewMessage stored in it; which will be consumed by CompanyService
        companyService.updateCompanyRating(reviewMessage);
    }
}
