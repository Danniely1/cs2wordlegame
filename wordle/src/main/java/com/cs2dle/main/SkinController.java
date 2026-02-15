package com.cs2dle.main;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SkinController {
    private final SkinRepository repository;
    private Skin ans;

    public SkinController(SkinRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/Skins")
    List<Skin> skins() {
        return repository.findAll();
    }

    @GetMapping("/Skins/id/{id}")
    Skin skin(@PathVariable long id) {
        return repository.findById(id);
    }

    @GetMapping("/Skins/name/{name}")
    Skin skin(@PathVariable String name) {
        return repository.findBySkinName(name);
    }

    @GetMapping("/AllSkinNames")
    List<String> skinNames() {
        List<String> names = new ArrayList<>();
        repository.findAll().forEach(x -> names.add(x.getSkinName()));
        return names;
    }

    @GetMapping("/Guess/{name}")
    Object guess(@PathVariable String name) {
        if (ans == null)
        {
            ans = repository.findById((long)(Math.random() * 7) + 1);
        }
        Skin skinGuess = repository.findBySkinName(name);
        if (skinGuess != null) {
            if (!skinGuess.equals(ans)) {
                return skinGuess.compareSet(ans);
            } else {
                return null; //correct guess
            }
        }
        return null; //invalid skin err
    }
}
