package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("totalInventory", bookService.getTotalInventory());
        return "index";
    }

    @PostMapping("/purchase/{id}")
    public String purchase(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean success = bookService.purchaseBook(id);
        if (success) {
            redirectAttributes.addFlashAttribute("message", "Purchase successful!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Unable to purchase — book not found or out of stock.");
        }
        return "redirect:/";
    }
}
