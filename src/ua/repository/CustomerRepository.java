package ua.repository;

import ua.model.Customer;
import ua.util.Utils;

import java.util.List;
import java.util.stream.Collectors;

public class CustomerRepository extends GenericRepository<Customer> {

    public CustomerRepository() {
        super(Customer::email);
    }
    public List<Customer> findByEmailDomain(String domain) {
        Utils.logger.info("Пошук клієнтів з доменом пошти: " + domain);
        return items.stream()
                .filter(c -> c.email().endsWith(domain))
                .collect(Collectors.toList());
    }

    public List<String> getAllFullNames() {
        return items.stream()
                .map(Customer::getFullName)
                .collect(Collectors.toList());
    }
}