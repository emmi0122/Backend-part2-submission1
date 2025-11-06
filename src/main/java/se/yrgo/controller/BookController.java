package se.yrgo.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import se.yrgo.domain.Book;

@Controller
public class BookController {
    private List<Book> listOfBooks = new ArrayList<>();

    public BookController() {
        listOfBooks.add(new Book("Red Queen", "Victoria Aveyard", "Fantasy"));
        listOfBooks.add(new Book("The Girl with the Dragon Tattoo", "Stieg Larsson", "Mystery"));
        listOfBooks.add(new Book("Pride and Prejudice", "Jane Austen", "Romance"));
        listOfBooks.add(new Book("Sapiens: A Brief History of Humankind", "Yuval Noah Harari", "History"));
        listOfBooks.add(new Book("1984", "George Orwell", "Science Fiction"));
        listOfBooks.add(new Book("The Night Circus", "Erin Morgenstern", "Fantasy"));
        listOfBooks.add(new Book("It", "Stephen King", "Horror"));
    }

    @GetMapping("/home")
    public ModelAndView homePage() {
        LocalDate date = LocalDate.now();
        return new ModelAndView("home", "book", date);
    }

    @GetMapping("/books")
    public ModelAndView listOfBooks() {
        return new ModelAndView("books", "books", listOfBooks);
    }

    @GetMapping("/genre")
    public ModelAndView bookGenres(@RequestParam(required = false) String type) {
        List<Book> books = new ArrayList<>();

        if (type != null) {
            for (Book book : listOfBooks) {
                if (type.equalsIgnoreCase(book.getGenre())) {
                    books.add(book);
                }
            }

            return new ModelAndView("genre", "books", books);
        } else {
            Set<String> listOfGenres = new TreeSet<>();

            for (Book book : listOfBooks) {
                listOfGenres.add(book.getGenre());
            }

            return new ModelAndView("genre", "genres", listOfGenres);
        }
    }
}