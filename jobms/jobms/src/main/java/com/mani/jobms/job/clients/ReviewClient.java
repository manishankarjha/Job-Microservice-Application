package com.mani.jobms.job.clients;

import com.mani.jobms.job.external.Review;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "reviewms")
public interface ReviewClient {

    @GetMapping("/reviews")
    List<Review> getReviews(@RequestParam Long companyId);
}
