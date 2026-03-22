package com.example.salon.controller;


import com.example.salon.entity.Customer;
import com.example.salon.entity.Salon;
import com.example.salon.service.SalonService;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UserController {
    private final SalonService salonService;

    public UserController(SalonService salonService) {
        this.salonService = salonService;
    }
    @GetMapping("/best-salon")
    public Salon getBestSalon(){
        return salonService.getBestSalon();
    }
    @PostMapping("/salons/{salonId}/customers")
    public Customer addCustomerToQueue(@PathVariable Long salonId,@RequestBody Customer customer){
        return salonService.addCustomer(salonId, customer.getName());
    }
}
