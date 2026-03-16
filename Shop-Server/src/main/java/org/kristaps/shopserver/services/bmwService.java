package org.kristaps.shopserver.services;

import java.util.List;

import org.kristaps.shopserver.models.bmwModel;
import org.kristaps.shopserver.repositories.bmwRepository;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class bmwService {

    private final bmwRepository bmwRepository;

    public Long createBmw(bmwModel bmw) {
        bmw.setAttelaUrl("");
        bmwModel savedBmw = bmwRepository.save(bmw);
        return savedBmw.getId();
    }

    public List<bmwModel> findAllBmws() {
        return bmwRepository.findAll();
    }
}
