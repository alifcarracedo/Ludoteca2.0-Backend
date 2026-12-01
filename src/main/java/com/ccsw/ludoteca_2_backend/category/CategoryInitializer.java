package com.ccsw.ludoteca_2_backend.category;

import com.ccsw.ludoteca_2_backend.category.model.Category;
import com.ccsw.ludoteca_2_backend.category.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class CategoryInitializer implements CommandLineRunner {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {

        createCategory("GAME", "Cartas");
        createCategory("GAME", "Rol");
        createCategory("GAME", "Estrategia");

        createCategory("BOOK", "Aventura");
        createCategory("BOOK", "Romance");
        createCategory("BOOK", "Fantasía");
        createCategory("BOOK", "Terror");

        createCategory("MOVIE", "Acción");
        createCategory("MOVIE", "Drama");
        createCategory("MOVIE", "Sci-Fi");

        createCategory("MUSIC", "Rock");
        createCategory("MUSIC", "Pop");
        createCategory("MUSIC", "Clásica");

    }
    private void createCategory(String name, String subcategory) {

    if (!categoryRepository.existsByNameAndSubcategory(name, subcategory)){
    Category category = new Category();
    category.setName(name);
    category.setSubcategory(subcategory);
    categoryRepository.save((category));
    }

    }
}