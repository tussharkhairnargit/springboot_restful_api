package com.practice.restful.service;

import com.practice.restful.service.contract.PublicationServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.practice.restful.DTO.PublicationDTO;
import com.practice.restful.entity.Publication;
import com.practice.restful.repository.PublicationRepository;

@Service
public class PublicationServiceImpl implements PublicationServiceInterface {
    @Autowired
    public  PublicationRepository publicationRepository = null;

    //public final PublicationRepository publicationRepository = null;

//    public PublicationServiceImpl(PublicationRepository PublicationRepository) {
//        this.publicationRepository = PublicationRepository;
//    }

    public List<PublicationDTO> getAllPublications() {
        List<Publication> publications = publicationRepository.findAll();
        List<PublicationDTO> response = publications.stream().map(publication -> {
            PublicationDTO publicationDTO = new PublicationDTO();
            publicationDTO.setId(publication.getId());
            publicationDTO.setName(publication.getName());
            return publicationDTO;
        }).collect(Collectors.toList());
        return response;
    }

}
