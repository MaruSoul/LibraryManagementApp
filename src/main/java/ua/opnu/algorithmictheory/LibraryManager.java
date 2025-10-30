package ua.opnu.algorithmictheory;

import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private Repository<Book> bookRepository;
    private Repository<Magazine> magazineRepository;
    private Repository<DVD> dvdRepository;

    public LibraryManager() {
        this.bookRepository = new Repository<>();
        this.magazineRepository = new Repository<>();
        this.dvdRepository = new Repository<>();
    }

    public void addItem(LibraryItem item) {
        if (item instanceof Book) {
            bookRepository.add((Book) item);
        }

        if (item instanceof Magazine) {
            magazineRepository.add((Magazine) item);
        }

        if (item instanceof DVD) {
            dvdRepository.add((DVD) item);
        }
    }

    public List<LibraryItem> getAllItems() {
        List<LibraryItem> allItems = new ArrayList<>();
        allItems.addAll(bookRepository.getAll());
        allItems.addAll(magazineRepository.getAll());
        allItems.addAll(dvdRepository.getAll());
        return allItems;
    }

    public List<LibraryItem> searchAll(String query) {
        List<LibraryItem> results = new ArrayList<>();
        results.addAll(bookRepository.search(query));
        results.addAll(magazineRepository.search(query));
        results.addAll(dvdRepository.search(query));
        return results;
    }

    public LibraryItem findById(String id) {
        LibraryItem book = bookRepository.findById(id);
        if (book != null) {
            return book;
        }

        LibraryItem magazine = magazineRepository.findById(id);
        if (magazine != null) {
            return magazine;
        }

        LibraryItem dvd = dvdRepository.findById(id);
        if (dvd != null) {
            return dvd;
        }

        return null;
    }
}