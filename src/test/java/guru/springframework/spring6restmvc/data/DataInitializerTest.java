package guru.springframework.spring6restmvc.data;

import guru.springframework.spring6restmvc.repositories.BeerRepository;
import guru.springframework.spring6restmvc.repositories.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class DataInitializerTest {

    private static final Long NUMBER_OF_CUSTOMERS = 2L;
    private static final Long NUMBER_OF_BEERS = 3L;

    @Autowired
    private BeerRepository beerRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @BeforeEach
    void setUp() {
        var initializer = new DataInitializer(beerRepository, customerRepository);
        initializer.initialize();
    }

    @Test
    void testInitialize() {
        var numberOfBeers = beerRepository.count();
        var numberOfCustomers = customerRepository.count();

        assertEquals(NUMBER_OF_BEERS, numberOfBeers);
        assertEquals(NUMBER_OF_CUSTOMERS, numberOfCustomers);
    }
}