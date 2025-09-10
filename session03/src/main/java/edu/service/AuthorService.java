package edu.service;

import edu.model.dto.request.AuthorDTO;
import edu.model.entity.Author;

import java.util.List;

public interface AuthorService {
    List<Author> getAllAuthors();

    Author getAuthorById(Long id);

    Author createAuthor(Author author);

    Author updateAuthor(Long id, Author author);

    void deleteAuthor(Long id);

    Author updateAuthor1(Long id, AuthorDTO authorDTO);
}
