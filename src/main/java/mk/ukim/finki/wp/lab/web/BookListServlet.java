package mk.ukim.finki.wp.lab.web;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.BookService;
import mk.ukim.finki.wp.lab.service.BookServiceImpl;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.List;

@WebServlet(name="booklist-servlet",urlPatterns = "/*")
public class BookListServlet extends HttpServlet {
    private final BookService bookService;
    private final SpringTemplateEngine templateEngine;
    public BookListServlet(BookService bookService,SpringTemplateEngine templateEngine) {
        this.bookService = bookService;
        this.templateEngine = templateEngine;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        IWebExchange iWebExchange= JakartaServletWebApplication.buildApplication(getServletContext()).buildExchange(req, resp);
        WebContext context=new WebContext(iWebExchange);

        String filter_n=req.getParameter("filter_name");
        Double filter_r= (double) -1;
        List<Book> books=null;
        try{
            filter_r=Double.parseDouble(req.getParameter("filter_rating"));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        if (filter_n!=null && filter_r!=-1 && !filter_n.isEmpty()) {
            books=bookService.searchBooks(filter_n,filter_r);
        }
        else{
            books=bookService.listAll();
        }

        context.setVariable("books", books);

        templateEngine.process("listBooks.html", context, resp.getWriter());



    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        <input type="text" th:name="readerName" required><br/>
//      <label>Your Address:</label>
//      <input type="text" th:name="readerAddress" required><br/>
//
//      <h2>Choose number of copies:</h2>
//      <input type="number" th:name="numCopies" min="1" max="10" required><br/>
            String book=req.getParameter("book_radio");
            String name=req.getParameter("readerName");
            String address=req.getParameter("readerAdress");
            Long num_copies= Long.valueOf(req.getParameter("numCopies"));
            req.getSession().setAttribute("book", book);
            req.getSession().setAttribute("name", name);
            req.getSession().setAttribute("address", address);
            req.getSession().setAttribute("num_copies", num_copies);
            resp.sendRedirect("/bookReservation");
    }
}
