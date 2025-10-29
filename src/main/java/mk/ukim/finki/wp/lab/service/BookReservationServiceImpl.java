package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.repository.BookRepository;
import mk.ukim.finki.wp.lab.repository.BookReservationRepository;
import org.springframework.stereotype.Service;

@Service
public class BookReservationServiceImpl implements BookReservationService {
    private final BookReservationRepository bookReservationRepository;
    public BookReservationServiceImpl(BookReservationRepository bookReservationRepository) {
        this.bookReservationRepository = bookReservationRepository;
    }
    @Override
    public BookReservation placeReservation(String bookTitle, String readerName, String readerAddress, long numberOfCopies) {
        if (bookTitle==null && readerName==null && readerAddress==null && numberOfCopies<0) {
            throw new IllegalArgumentException("Book title and reader name cannot be null");
        }
        BookReservation b_r= new BookReservation(bookTitle,readerName,readerAddress,numberOfCopies);
        return bookReservationRepository.save(b_r);
    }
}
