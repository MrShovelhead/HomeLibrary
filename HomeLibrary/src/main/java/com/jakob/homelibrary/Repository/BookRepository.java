package com.jakob.homelibrary.Repository;

import com.jakob.homelibrary.Entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long> {
}
