package in.ashokit.runner;

import in.ashokit.model.Customer;
import in.ashokit.model.Order;
import in.ashokit.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.Callable;

@Component
@Transactional
public class MyApplicationRunner implements ApplicationRunner {

    @Autowired
    CustomerRepository repository;


    @Override
    public void run(ApplicationArguments args) throws Exception{
        //saveCostumerWithOrder();
      //fetchCustomer();
        removeCustomer();
    }
    public void removeCustomer(){
        repository.deleteById(101L);
    }
    public void fetchCustomer(){
        Customer customer = repository.findById(101L).get();
        System.out.println("ID :"+customer.getId());
        System.out.println("Name :"+customer.getName());
        List<Order> orderList = customer.getOrderList();
        System.out.println("Customer Order List");
        orderList.forEach(System.out::println);

        }





    public void saveCostumerWithOrder() {
        Customer customer = new Customer();
        customer.setId(101L);
        customer.setName("Allen");

        Order order1 = new Order(1020L, LocalDate.of(2026, 7, 25), "Delevered");
        Order order2 = new Order(1021L, LocalDate.of(2026, 7, 14), "Pending");
        Order order3 = new Order(1022L, LocalDate.of(2026, 7, 20), "Delivered");

        List<Order> orderList = List.of(order1, order2, order3);
        customer.setOrderList(orderList);
        repository.save(customer);

    }
}


