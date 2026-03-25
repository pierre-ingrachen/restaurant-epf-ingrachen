package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.PlatDao;
import fr.epf.restaurant.model.Plat;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
@RequestMapping("/api/plats")
@CrossOrigin
public class PlatController {
    private final PlatDao platDao;

    public PlatController(PlatDao platDao) {
        this.platDao = platDao;
    }

    @GetMapping()
    public List<Plat> getAllPlats() {
        return platDao.findAll();
    }

    @GetMapping("/{id}")
    public Plat getPlatById(@PathVariable Long id) {
        return platDao.findById(id);
    }
}
