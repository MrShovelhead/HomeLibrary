package com.jakob.homelibrary.Service;

import com.jakob.homelibrary.Entities.Book;
import com.jakob.homelibrary.Repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;


    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }


    public Book save(Book book){
        return bookRepository.save(book);
    }

    public List<Book> findAll(){
        return bookRepository.findAll();
    }

    public Book findById(Long id) {
        return bookRepository.findById(id).orElseThrow();
    }

    public void deleteById(Long id){
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
        }
    }
}
