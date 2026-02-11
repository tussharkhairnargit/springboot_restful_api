package com.practice.restful.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;


import com.practice.restful.service.contract.PublicationServiceInterface;
import com.practice.restful.DTO.PublicationDTO;
import java.util.List;

@RestController ()
@RequestMapping("/api/publication")
public class PublicationController {

    public final PublicationServiceInterface publicationService;

    public PublicationController(PublicationServiceInterface publicationService) {
        this.publicationService = publicationService;
    }

    @GetMapping("/all")
    public List<PublicationDTO> getAllPublications(){
        return publicationService.getAllPublications();
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to Publication API. Use /api/publication to access data.";
    }
}
