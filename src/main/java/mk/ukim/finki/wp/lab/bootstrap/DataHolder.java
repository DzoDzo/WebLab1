package mk.ukim.finki.wp.lab.bootstrap;

import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DataHolder {
    public static List<Book> books = new ArrayList<Book>(); //иницијализирана со 10 вредности
    public static List<BookReservation> reservations = new ArrayList<BookReservation>();
    public DataHolder() {
        for (int i=0;i<10;i++)
        {
            books.add(new Book("Kniga"+i,"80s funk",(7.19%i==0?1:i)*1.125));
        }

    }
}
