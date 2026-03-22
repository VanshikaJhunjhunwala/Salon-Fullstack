package com.example.salon.service;



import com.example.salon.entity.Customer;
import com.example.salon.entity.Salon;
import com.example.salon.repository.CustomerRepository;
import com.example.salon.repository.SalonRepository;
import org.springframework.stereotype.Service;

import java.util.*;
@Service
public class SalonService {
    private final SalonRepository salonRepository;
    private final CustomerRepository customerRepository;
    private final Map<Long,Queue<Customer>> salonQueues=new HashMap<>();

    public SalonService(SalonRepository salonRepository, CustomerRepository customerRepository) {
        this.salonRepository = salonRepository;
        this.customerRepository = customerRepository;
    }
    public Salon addSalon(Salon salon){
        Salon saved=salonRepository.save(salon);
        salonQueues.put(saved.getId(),new LinkedList<>());
        return saved;
    }
    public Customer addCustomer(Long salonId,String name){
        salonRepository.findById(salonId)
                .orElseThrow(() -> new RuntimeException("Salon not found"));
        Customer customer=new Customer();
        customer.setName(name);
        Customer savedCustomer=customerRepository.save(customer);
        Queue<Customer> queue = salonQueues.computeIfAbsent(salonId, k -> new LinkedList<>());
        queue.add(savedCustomer);
        return savedCustomer;
    }
    public Customer removeCustomer(Long salonId) {
        Queue<Customer> queue = salonQueues.get(salonId);
        if (queue == null || queue.isEmpty()) throw new RuntimeException("Salon not found or no customers");
        Customer removed = queue.poll();
        customerRepository.deleteById(removed.getId());
        return removed;
    }
    public List<Customer> getCustomers(Long salonId){
        Queue<Customer> queue=salonQueues.get(salonId);
        if(queue==null) return Collections.emptyList();
        return new ArrayList<>(queue);
    }
    public Salon getBestSalon(){
        long bestSalonId=-1;
        int minSize=Integer.MAX_VALUE;
        for(Map.Entry<Long,Queue<Customer>> entry:salonQueues.entrySet()){
            if(entry.getValue().size() < minSize){
                minSize=entry.getValue().size();
                bestSalonId=entry.getKey();
            }
        }
        return salonRepository.findById(bestSalonId)
                .orElseThrow(()->new RuntimeException("No Salon found"));
    }
    public Queue<Customer> getQueue(Long salonId){
        return salonQueues.getOrDefault(salonId,new LinkedList<>());
    }
    public Salon updateSalon(Long salonId,Salon updatedSalon){
        Salon existingSalon = salonRepository.findById(salonId)
                .orElseThrow(() -> new RuntimeException("Salon not found"));

        existingSalon.setName(updatedSalon.getName());
        existingSalon.setLocation(updatedSalon.getLocation());
        existingSalon.setOwnerName(updatedSalon.getOwnerName());

        return salonRepository.save(existingSalon);
    }
}
