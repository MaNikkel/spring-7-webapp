package guru.springframework.spring7webapp.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import guru.springframework.spring7webapp.domain.Author;
import guru.springframework.spring7webapp.domain.Book;
import guru.springframework.spring7webapp.domain.Publisher;
import guru.springframework.spring7webapp.repositories.AuthorRepository;
import guru.springframework.spring7webapp.repositories.BookRepository;
import guru.springframework.spring7webapp.repositories.PublisherRepository;

@Component
public class BootstrapData implements CommandLineRunner {

  private final AuthorRepository authorRepository;
  private final BookRepository bookRepository;
  private final PublisherRepository publisherRepository;

  public BootstrapData(
    AuthorRepository ar,
    BookRepository br,
    PublisherRepository pr
  ) {
    this.authorRepository = ar;
    this.bookRepository = br;
    this.publisherRepository = pr;
  }

  @Override
  public void run(String... args) throws Exception {
    Author a = new Author();

    a.setFirstName("Fritz");
    a.setLastName("Nikkel");

    Book b = new Book();
    b.setTitle("Como passear sem medo");
    b.setIsbn("11122233");

    Publisher p = new Publisher();
    p.setCity("Curitiba");

    Publisher pSaved = this.publisherRepository.save(p);
    Author aSaved = this.authorRepository.save(a);
    Book bSaved = bookRepository.save(b);



    aSaved.getBooks().add(bSaved);
    bSaved.getAuthors().add(aSaved);

    authorRepository.save(aSaved);
    bookRepository.save(bSaved);

    System.out.println(pSaved.toString());

  }
  
}
