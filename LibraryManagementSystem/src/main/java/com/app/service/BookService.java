package com.app.service;

import java.util.List;

import com.app.entity.Book;

public interface BookService {
	public List<Book> getBooks();
    public void saveBook(Book theBook);
    public Book getBook(int theId);
    public void deleteBook(int theId);

}
