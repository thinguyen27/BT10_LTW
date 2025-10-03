package com.bookstore.controller;

import com.bookstore.model.Book_23110331;
import com.bookstore.service.BookService_23110331;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController_23110331 {

    private final BookService_23110331 bookService;

    public BookController_23110331(BookService_23110331 bookService) {
        this.bookService = bookService;
    }

    // Danh sách tất cả sách
    @GetMapping
    public String listBooks(Model model) {
        List<Book_23110331> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "books"; // -> WEB-INF/views/books.jsp
    }

    // Xem chi tiết sách
    @GetMapping("/{id}")
    public String viewBook(@PathVariable("id") int id, Model model) {
        Book_23110331 book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "book-detail"; // -> WEB-INF/views/book-detail.jsp
    }

    // Form thêm sách
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book_23110331());
        return "book-form";
    }

    // Lưu sách (tạo hoặc cập nhật)
    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Book_23110331 book) {
        bookService.saveBook(book);
        return "redirect:/books";
    }

    // Xóa sách
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
