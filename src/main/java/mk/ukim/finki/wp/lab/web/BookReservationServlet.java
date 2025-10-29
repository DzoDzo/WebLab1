package mk.ukim.finki.wp.lab.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;

@WebServlet(name="bookreservation-srvlet",urlPatterns = "/bookReservation")
public class BookReservationServlet extends HttpServlet {
    private final BookReservationService bookReservationService;
    private final SpringTemplateEngine templateEngine;
    public BookReservationServlet(BookReservationService bookReservationService,SpringTemplateEngine templateEngine) {
        this.bookReservationService = bookReservationService;
        this.templateEngine = templateEngine;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        IWebExchange iweb= JakartaServletWebApplication.buildApplication(getServletContext()).buildExchange(req, resp);
        WebContext webContext=new WebContext(iweb);

        String book_title=(String) req.getSession().getAttribute("book");
        String reader_adress=(String) req.getSession().getAttribute("readerAdress");
        String reader_name=(String) req.getSession().getAttribute("name");
        Long num_copies=(Long) req.getSession().getAttribute("num_copies");

        bookReservationService.placeReservation(book_title,reader_name,reader_adress,num_copies);
        webContext.setVariable("booktitle",book_title);
        webContext.setVariable("name",reader_name);
        webContext.setVariable("num_copies",num_copies);
        webContext.setVariable("ip",req.getRemoteAddr());

        templateEngine.process("reservationConfirmation", webContext, resp.getWriter());
    }
}
