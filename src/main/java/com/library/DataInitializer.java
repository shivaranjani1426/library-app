package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with 10 authors and 10 books on application startup.
 *
 * Uses a guard (count() == 0) so data is only inserted once even if the
 * application is restarted without recreating the schema.
 *
 * Entities are saved via the repositories directly to avoid triggering
 * the duplicate-name check in AuthorService (which is a feature, not a bug,
 * but would fail on re-seed).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private AuthorRepository authorRepository;
    @Autowired private BookRepository   bookRepository;

    @Override
    public void run(String... args) {
        // Guard: only seed when tables are empty
        if (authorRepository.count() > 0) {
            System.out.println("ℹ️  Database already populated — skipping seed.");
            return;
        }

        // ============================================================
        //  10 Authors
        // ============================================================
       Author a1 = authorRepository.save(new Author("R.K. Narayan",
        "Indian",
        "One of India’s most celebrated English-language novelists, best known for creating " +
        "the fictional town of Malgudi. His works portray simple everyday life with humor and insight."));

Author a2 = authorRepository.save(new Author("Jane Austen",
        "British",
        "English novelist known for her sharp social commentary and romantic fiction. " +
        "Her famous works include Pride and Prejudice and Sense and Sensibility."));

Author a3 = authorRepository.save(new Author("Paulo Coelho",
        "Brazilian",
        "Internationally acclaimed author best known for The Alchemist, a philosophical novel " +
        "about following one’s dreams and destiny."));

Author a4 = authorRepository.save(new Author("Chetan Bhagat",
        "Indian",
        "Popular contemporary Indian author known for youth-oriented novels such as Five Point Someone " +
        "and 2 States, which inspired successful Bollywood films."));

Author a5 = authorRepository.save(new Author("Leo Tolstoy",
        "Russian",
        "Legendary Russian novelist and philosopher best known for War and Peace and Anna Karenina. " +
        "His works explore morality, history, and human emotions."));

Author a6 = authorRepository.save(new Author("Agatha Christie",
        "British",
        "World-famous mystery writer often called the Queen of Crime. She created iconic detectives " +
        "Hercule Poirot and Miss Marple."));

Author a7 = authorRepository.save(new Author("Arundhati Roy",
        "Indian",
        "Booker Prize-winning Indian author and activist known for The God of Small Things and " +
        "her political and environmental essays."));

Author a8 = authorRepository.save(new Author("Dan Brown",
        "American",
        "Thriller novelist best known for The Da Vinci Code and Angels & Demons, combining history, " +
        "mystery, and conspiracy themes."));

Author a9 = authorRepository.save(new Author("Khaled Hosseini",
        "Afghan-American",
        "Author of bestselling novels such as The Kite Runner and A Thousand Splendid Suns, " +
        "focusing on family, war, and resilience in Afghanistan."));

Author a10 = authorRepository.save(new Author("J.R.R. Tolkien",
        "British",
        "English writer and scholar regarded as the father of modern fantasy literature. " +
        "Best known for The Hobbit and The Lord of the Rings trilogy."));

        // ============================================================
        //  10 Books  (one per author)
        // ============================================================
        bookRepository.save(new Book("1984",
                "978-0-452-28423-4", "Dystopian Fiction", 1949, a1));

        bookRepository.save(new Book("Harry Potter and the Philosopher's Stone",
                "978-0-7475-3269-9", "Fantasy", 1997, a2));

        bookRepository.save(new Book("Norwegian Wood",
                "978-0-375-70402-7", "Literary Fiction", 1987, a3));

        bookRepository.save(new Book("One Hundred Years of Solitude",
                "978-0-06-088328-7", "Magical Realism", 1967, a4));

        bookRepository.save(new Book("Beloved",
                "978-1-4000-3341-6", "Historical Fiction", 1987, a5));

        bookRepository.save(new Book("Crime and Punishment",
                "978-0-14-044913-6", "Psychological Fiction", 1866, a6));

        bookRepository.save(new Book("Purple Hibiscus",
                "978-1-61695-677-6", "Literary Fiction", 2003, a7));

        bookRepository.save(new Book("The Remains of the Day",
                "978-0-679-73172-5", "Literary Fiction", 1989, a8));

        bookRepository.save(new Book("The House of the Spirits",
                "978-0-553-38380-1", "Magical Realism", 1982, a9));

        bookRepository.save(new Book("The Left Hand of Darkness",
                "978-0-441-47812-5", "Science Fiction", 1969, a10));

        System.out.println("✅ Sample data loaded: 10 Authors and 10 Books");
    }
}
