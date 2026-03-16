package org.kristaps.shopserver.controllers;

import java.util.List;

import org.kristaps.shopserver.models.bmwModel;
import org.kristaps.shopserver.services.bmwService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = { "*" }, allowedHeaders = "*", methods = { RequestMethod.GET, RequestMethod.POST,
        RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS })
public class bmwController {

    private final bmwService bmwService;

    @PostMapping("/api/v1/bmw")
    public ResponseEntity<Long> createBmw(@RequestBody bmwModel bmw) {
        return new ResponseEntity<>(bmwService.createBmw(bmw), HttpStatus.CREATED);
    }

    @GetMapping("/api/v1/bmw")
    public ResponseEntity<List<bmwModel>> getAllBmws() {
        try {
            return new ResponseEntity<>(bmwService.findAllBmws(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
