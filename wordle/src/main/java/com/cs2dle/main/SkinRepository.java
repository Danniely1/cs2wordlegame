package com.cs2dle.main;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface SkinRepository extends CrudRepository<Skin, Long> {
    List<Skin> findAll();

    Skin findById(long id);

    Skin findBySkinName(String skinName);
}
