package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dao.BookDao;
import com.app.entity.Book;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookDao bookDao;

	@Override
	@Transactional
	public List<Book> getBooks() {
		// TODO Auto-generated method stub
		return bookDao.getBooks();
	}

	@Override
	@Transactional
	public void saveBook(Book theBook) {
		// TODO Auto-generated method stub
		bookDao.saveBook(theBook);

	}

	@Override
	@Transactional
	public Book getBook(int theId) {
		// TODO Auto-generated method stub
		return bookDao.getBook(theId);
	}

	@Override
	public void deleteBook(int theId) {
		// TODO Auto-generated method stub
		bookDao.deleteBook(theId);
	}

}
