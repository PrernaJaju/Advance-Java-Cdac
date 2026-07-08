package com.app.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.app.entity.Book;

@Repository
public class BookImpl implements BookDao  {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Override
	public List<Book> getBooks() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Query<Book> query= session.createQuery("from Book", Book.class);
		List<Book> list=query.list();
		return list;
	}

	@Override
	public void saveBook(Book theBook) {
		// TODO Auto-generated method stub
		Session session=sessionFactory.getCurrentSession();
		session.merge(theBook);
	}

	@Override
	public Book getBook(int theId) {
		// TODO Auto-generated method stub
		
		Session session =sessionFactory.getCurrentSession();
		Book theBook = session.get(Book.class,theId);
		return theBook;
		
	}

	@Override
	public void deleteBook(int theId) {
		// TODO Auto-generated method stub
		 
		Session session = sessionFactory.getCurrentSession();
		Book theBook=session.get(Book.class, theId);
		if(theBook!=null) {
			session.remove(theBook);
		}
	}

}

