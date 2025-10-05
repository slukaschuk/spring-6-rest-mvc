package guru.springframework.spring6restmvc.data;

import guru.springframework.spring6restmvc.entities.Beer;
import guru.springframework.spring6restmvc.entities.Customer;
import guru.springframework.spring6restmvc.model.BeerStyle;
import guru.springframework.spring6restmvc.repositories.BeerRepository;
import guru.springframework.spring6restmvc.repositories.CustomerRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Component
public class DataInitializer {

    private final BeerRepository beerRepository;

    private final CustomerRepository customerRepository;

    public DataInitializer(BeerRepository beerRepository, CustomerRepository customerRepository) {
        this.beerRepository = beerRepository;
        this.customerRepository = customerRepository;
    }

    public void initialize() {
        beerRepository.deleteAll();
        var beers = getBeers();
        beerRepository.saveAll(beers);

        customerRepository.deleteAll();
        var customers = getCustomers();
        customerRepository.saveAll(customers);
    }

    private ArrayList<Beer> getBeers() {
        var beerList = new ArrayList<Beer>();
        var beer1 = Beer.builder()
                .beerName("Galaxy Cat")
                .beerStyle(BeerStyle.PALE_ALE)
                .upc("12356")
                .price(new BigDecimal("12.99"))
                .quantityOnHand(122)
                .createdDate(LocalDateTime.now())
                .build();

        var beer2 = Beer.builder()
                .beerName("Crank")
                .beerStyle(BeerStyle.PALE_ALE)
                .upc("12356222")
                .price(new BigDecimal("11.99"))
                .quantityOnHand(392)
                .createdDate(LocalDateTime.now())
                .build();

        var beer3 = Beer.builder()
                .beerName("Sunshine City")
                .beerStyle(BeerStyle.IPA)
                .upc("12356")
                .price(new BigDecimal("13.99"))
                .quantityOnHand(144)
                .createdDate(LocalDateTime.now())
                .build();

        beerList.add(beer1);
        beerList.add(beer2);
        beerList.add(beer3);

        return beerList;
    }

    private ArrayList<Customer> getCustomers() {
        var customers = new ArrayList<Customer>();
        var customer1 = Customer.builder()
                .name("Customer 1")
                .createdDate(LocalDateTime.now())
                .build();

        var customer2 = Customer.builder()
                .name("Customer 2")
                .createdDate(LocalDateTime.now())
                .build();

        customers.add(customer1);
        customers.add(customer2);

        return customers;
    }
}
