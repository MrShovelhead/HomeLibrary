package com.jakob.homelibrary.Controllers;

import com.jakob.homelibrary.Entities.Book;
import com.jakob.homelibrary.Repository.BookRepository;
import com.jakob.homelibrary.Service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookController {
    //private final BookRepository bookRepository;
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books")
    public String getBooks(Model model){
        var allBooks = bookService.findAll();
        model.addAttribute("books",allBooks);
        return "books";
    }

    @PostMapping("/books")
    public String addBook(
            @RequestParam String title,
            @RequestParam String author,
            @RequestParam int pages,
            @RequestParam(defaultValue = "false") boolean hardback
    ){
        Book book = new Book(title,author,pages,hardback);
        bookService.save(book);
        return "redirect:/books";
    }
    @PostMapping("/books/delete")
    public String deleteBook(@RequestParam long id) {
        bookService.deleteById(id);
        return "redirect:/books";
    }


    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model){
        Book editBook = bookService.findById(id);
        model.addAttribute("book",editBook);
        return "edit-book";
    }


    @PostMapping("/books/update")
    public String updateBook(
            @RequestParam Long id,
            @RequestParam String title,
            @RequestParam String author,
            @RequestParam int pages,
            @RequestParam(defaultValue = "false") boolean hardback
    ){
        Book updatedBook = bookService.findById(id);

        updatedBook.setTitle(title);
        updatedBook.setAuthor(author);
        updatedBook.setPages(pages);
        updatedBook.setHardback(hardback);

        bookService.save(updatedBook);

        return "redirect:/books";
    }


}
