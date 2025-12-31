package com.du.map3.controller;

import com.du.map3.entity.Cctv;
import com.du.map3.repository.CctvRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CctvController {

    private CctvRepository cctvRepository;

    @GetMapping("/cctv")
    public List<Cctv> findAll() {
        return cctvRepository.findAll();
    }

    @GetMapping("/")
    public String map() {
        return "map";
    }
}
