package klu.Skill6;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

	List<Book> bookList = new ArrayList<>();

	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome to the Online Library System";
	}

	@GetMapping("/count")
	public int countBooks() {
		return 100;
	}

	@GetMapping("/price")
	public double price() {
		return 499.99;
	}

	@GetMapping("/books")
	public List<String> getBooks() {

		List<String> books = new ArrayList<>();

		books.add("Java Programming");
		books.add("Spring Boot Guide");
		books.add("Data Structures");

		return books;
	}

	@GetMapping("/books/{id}")
	public String getBook(@PathVariable int id) {
		return "Book details for ID: " + id;
	}

	@GetMapping("/search")
	public String search(@RequestParam String title) {
		return "Searching for book titled: " + title;
	}

	@GetMapping("/author/{name}")
	public String author(@PathVariable String name) {
		return "Books written by author: " + name;
	}

	@PostMapping("/addbook")
	public String addBook(@RequestBody Book book) {
		bookList.add(book);
		return "Book added successfully";
	}

	@GetMapping("/viewbooks")
	public List<Book> viewBooks() {
		return bookList;
	}

}