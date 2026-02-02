package com.cs2dle.main;

import org.springframework.data.repository.CrudRepository;

public interface SkinRepository extends CrudRepository<Skin, Long> {
    Skin findById(long id);

    Skin findBySkinName(String skinName);
}
