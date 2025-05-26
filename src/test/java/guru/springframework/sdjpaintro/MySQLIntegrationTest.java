package guru.springframework.sdjpaintro;

import guru.springframework.sdjpaintro.domain.AuthorUuid;
import guru.springframework.sdjpaintro.domain.BookNatural;
import guru.springframework.sdjpaintro.domain.BookUuid;
import guru.springframework.sdjpaintro.domain.composite.AuthorComposite;
import guru.springframework.sdjpaintro.domain.composite.AuthorEmbedded;
import guru.springframework.sdjpaintro.domain.composite.NameId;
import guru.springframework.sdjpaintro.repositories.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ActiveProfiles("local")
@DataJpaTest
@ComponentScan(basePackages = {"guru.springframework.sdjpaintro.bootstrap"})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class MySQLIntegrationTest {

    @Autowired
    BookRepository bookRepository;

    @Autowired
    AuthorUuidRepository authorUuidRepository;

    @Autowired
    BookUuidRepository bookUuidRepository;

    @Autowired
    BookNaturalRepository bookNaturalRepository;

    @Autowired
    AuthorCompositeRepository authorCompositeRepository;

    @Autowired
    AuthorEmbeddedRepository authorEmbeddedRepository;


    @Test
    void authorEmbeddedTest() {
        NameId nameId = new NameId("Ravil", "Kh");
        AuthorEmbedded authorEmbedded = new AuthorEmbedded(nameId);

        AuthorEmbedded saved =  authorEmbeddedRepository.save(authorEmbedded);
        assertThat(saved).isNotNull();

        AuthorEmbedded fetched = authorEmbeddedRepository.getReferenceById(nameId);
        assertThat(fetched).isNotNull();


    }


    @Test
    void authorCompositeTest() {
        NameId nameId = new NameId("Rafa", "Kh");
        AuthorComposite authorComposite = new AuthorComposite();
        authorComposite.setFirstName(nameId.getFirstName());
        authorComposite.setLastName(nameId.getLastName());
        authorComposite.setCountry("UZ");

        AuthorComposite saved = authorCompositeRepository.save(authorComposite);
        assertThat(saved).isNotNull();

        AuthorComposite fetched = authorCompositeRepository.getReferenceById(nameId);
        assertThat(fetched).isNotNull();
    }

    @Test
    void bookNaturalTest() {
        BookNatural bookNatural = new BookNatural();
        bookNatural.setTitle("My book");
        BookNatural saved = bookNaturalRepository.save(bookNatural);

        BookNatural fetched = bookNaturalRepository.getReferenceById(saved.getTitle());
        assertThat(fetched).isNotNull();
    }

    @Test
    void testMySQL() {
        long countBefore = bookRepository.count();
        assertThat(countBefore).isEqualTo(2);
    }

    @Test
    void testAuthorUuid() {
        AuthorUuid authorUuid = new AuthorUuid();
        authorUuid.setFirstName("Ravil");
        authorUuid.setLastName("Khayrit");
        long countBefore = authorUuidRepository.count();
        AuthorUuid saved = authorUuidRepository.save(authorUuid);
        long countAfter =  authorUuidRepository.count();

        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();

        assertThat(countBefore + 1).isEqualTo(countAfter);

        AuthorUuid fetched = authorUuidRepository.getReferenceById(saved.getId());
        assertThat(fetched).isNotNull();



    }

    @Test
    void testBookUuid() {
        BookUuid bookUuid = new BookUuid();
        bookUuid.setTitle("Money Management");
        bookUuid.setIsbn("ISB12341234");
        bookUuid.setPublisher("London Publisher");

        long countBefore = bookUuidRepository.count();
        BookUuid saved = bookUuidRepository.save(bookUuid);
        long countAfter = bookUuidRepository.count();

        assertThat(countBefore + 1).isEqualTo(countAfter);

        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();

        BookUuid fetched = bookUuidRepository.getReferenceById(saved.getId());
        assertThat(fetched).isNotNull();
    }
}
