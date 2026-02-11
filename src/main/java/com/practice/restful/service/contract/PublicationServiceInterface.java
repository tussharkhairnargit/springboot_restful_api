package com.practice.restful.service.contract;

import java.util.List;

import com.practice.restful.DTO.PublicationDTO;

public interface PublicationServiceInterface {
    List<PublicationDTO> getAllPublications();
}
