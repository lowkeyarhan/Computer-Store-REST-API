package com.example.Desktop.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Desktop.models.Desktop;
import com.example.Desktop.repository.DesktopRepository;

@Service
public class DesktopService {
    @Autowired
    private DesktopRepository deskRepo;

    public List<Desktop> getAllDesktops() {
        return deskRepo.getAllDesktops();
    }

    public Desktop addDesktop(Desktop desktop) {
        return deskRepo.addDesktop(desktop);
    }

    public Desktop findById(String id) {
        return deskRepo.findById(id);
    }

    public void deleteDesktop(String id) {
        deskRepo.deleteDesktop(id);
    }

    public List<Desktop> findByCPU(String cpu) {
        return deskRepo.findByCPU(cpu);
    }

    public List<Desktop> findByPriceLessThanEqual(Double price) {
        return deskRepo.findByPriceLessThanEqual(price);
    }

    public List<Desktop> findByRAM(String ram) {
        return deskRepo.findByRAM(ram);
    }

    public List<Desktop> findByGPU(String gpu) {
        return deskRepo.findByGPU(gpu);
    }
}