package com.example.salon.controller;


import com.example.salon.entity.Customer;
import com.example.salon.entity.Salon;
import com.example.salon.service.SalonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Queue;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/admin")
public class AdminController {
    private final SalonService salonService;

    public AdminController(SalonService salonService) {
        this.salonService = salonService;
    }
    @PostMapping("/salons")
    public Salon addSalon(@RequestBody Salon salon){
        return salonService.addSalon(salon);
    }
    @PostMapping("/salons/{salonId}/customers")
    public Customer addCustomer(@PathVariable Long salonId,@RequestParam String name){
        return salonService.addCustomer(salonId,name);
    }
    @DeleteMapping("/salons/{salonId}/customers")
    public Customer removeCustomer(@PathVariable Long salonId){
        return salonService.removeCustomer(salonId);
    }
    @GetMapping("/salons/{salonId}/customers")
    public List<Customer> getCustomers(@PathVariable Long salonId){
        return salonService.getCustomers(salonId);
    }
    @GetMapping("/salons/{salonId}/queue")
    public Queue<Customer> getSalonQueue(@PathVariable Long salonId){
        return salonService.getQueue(salonId);
    }
    @PutMapping("/salons/{salonId}")
    public Salon updateSalon(@PathVariable Long salonId,@RequestBody Salon salon){
        return salonService.updateSalon(salonId,salon);
    }
}
