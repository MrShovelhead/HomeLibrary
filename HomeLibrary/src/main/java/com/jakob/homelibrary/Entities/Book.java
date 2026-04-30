package com.jakob.homelibrary.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String author;
    private int pages;
    private boolean isHardback;

    public Book(){
    }

    public Book( String title, String author, int pages, boolean isHardback) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.isHardback = isHardback;
    }



    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String tile) {
        this.title = tile;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public boolean isHardback() {
        return isHardback;
    }

    public void setHardback(boolean hardback) {
        isHardback = hardback;
    }

}
