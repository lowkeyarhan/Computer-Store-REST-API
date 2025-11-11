package com.example.Desktop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Desktop.models.Desktop;
import com.example.Desktop.service.DesktopService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/desktop")
public class DesktopController {

    @Autowired
    private DesktopService deskService;

    // fetch all computers available
    @GetMapping("")
    public List<Desktop> getAllDesktops() {
        return deskService.getAllDesktops();
    }

    // add a new computer
    @PostMapping("")
    public Desktop addDesktop(@RequestBody Desktop desktop) {
        return deskService.addDesktop(desktop);
    }

    // delete a computer by id
    @DeleteMapping("/delete/{id}")
    public boolean deleteDesktop(@PathVariable String id) {
        Desktop existingDesktop = deskService.findById(id);
        if (existingDesktop != null) {
            deskService.deleteDesktop(id);
            return true;
        } else {
            return false;
        }
    }

    // find a computer by CPU
    @GetMapping("/cpu/{cpu}")
    public List<Desktop> findByCPU(@PathVariable String cpu) {
        return deskService.findByCPU(cpu);
    }

    // find a computer by price less than or equal to given price
    @GetMapping("/price/{price}")
    public List<Desktop> findByPriceLessThanEqual(@PathVariable Double price) {
        return deskService.findByPriceLessThanEqual(price);
    }

    // find a computer by RAM
    @GetMapping("/ram/{ram}")
    public List<Desktop> findByRAM(@PathVariable String ram) {
        return deskService.findByRAM(ram);
    }

    // find a computer by GPU
    @GetMapping("/gpu/{gpu}")
    public List<Desktop> findByGPU(@PathVariable String gpu) {
        return deskService.findByGPU(gpu);
    }
}