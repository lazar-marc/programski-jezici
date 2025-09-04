package rs.ac.singidunum.controller;

import org.springframework.web.bind.annotation.*;
import rs.ac.singidunum.entity.Pas;
import rs.ac.singidunum.repo.PasRepository;

import java.util.List;

@RestController
@RequestMapping("/psi")
@CrossOrigin
public class PasController {

    private final PasRepository pasRepository;

    public PasController(PasRepository pasRepository) {
        this.pasRepository = pasRepository;
    }

    @GetMapping
    public List<Pas> getAllPsi() {
        return pasRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pas getPasById(@PathVariable Integer id) {
        return pasRepository.findById(id).orElseThrow(() -> new RuntimeException("Pas nije pronađen"));
    }

    @PostMapping
    public Pas addPas(@RequestBody Pas pas) {
        return pasRepository.save(pas);
    }

    @PutMapping("/{id}")
    public Pas updatePas(@PathVariable Integer id, @RequestBody Pas pas) {
        Pas existing = pasRepository.findById(id).orElseThrow(() -> new RuntimeException("Pas nije pronađen"));
        existing.setIme(pas.getIme());
        existing.setRasa(pas.getRasa());
        existing.setStarost(pas.getStarost());
        existing.setOpis(pas.getOpis());
        existing.setStatus(pas.getStatus());
        return pasRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deletePas(@PathVariable Integer id) {
        pasRepository.deleteById(id);
    }
}
