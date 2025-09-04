package rs.ac.singidunum.controller;

import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.*;
import rs.ac.singidunum.entity.Pas;
import rs.ac.singidunum.entity.Usvajanje;
import rs.ac.singidunum.repo.PasRepository;
import rs.ac.singidunum.repo.UsvajanjeRepository;

import java.util.List;
@RestController
@RequestMapping("/api/usvajanja")
@CrossOrigin
public class UsvajanjeController {
    private final UsvajanjeRepository usvajanjeRepository;
    private final PasRepository pasRepository;

    public UsvajanjeController(UsvajanjeRepository uRepo, PasRepository pRepo) {
        this.usvajanjeRepository = uRepo;
        this.pasRepository = pRepo;
    }

    @GetMapping
    public List<Usvajanje> getAll() {
        return usvajanjeRepository.findAll();
    }

    @PostMapping
    public Usvajanje create(@RequestBody Usvajanje usvajanje) {
        usvajanje.setId(null);

        Pas pas = pasRepository.findById(usvajanje.getPas().getId())
                .orElseThrow(() -> new RuntimeException("Pas sa ID " + usvajanje.getPas().getId() + " ne postoji"));

        if (pas.isDeleted()) {
            throw new RuntimeException("Pas sa ID " + pas.getId() + " je obrisan");
        }

        if (pas.getStatus() == Pas.Status.usvojen) {
            throw new RuntimeException("Pas je već usvojen");
        }

        pas.setStatus(Pas.Status.usvojen);
        pasRepository.save(pas);

        usvajanje.setPas(pas);

        return usvajanjeRepository.save(usvajanje);
    }

    @PutMapping("/{id}")
    public Usvajanje update(@PathVariable Integer id, @RequestBody Usvajanje usvajanje) {
        Usvajanje existing = usvajanjeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usvajanje ne postoji"));
        existing.setImeUsvojitelja(usvajanje.getImeUsvojitelja());
        existing.setKontakt(usvajanje.getKontakt());
        existing.setDatumUsvajanja(usvajanje.getDatumUsvajanja());
        Pas pas = pasRepository.findById(usvajanje.getPas().getId())
                .orElseThrow(() -> new RuntimeException("Pas ne postoji"));
        existing.setPas(pas);
        return usvajanjeRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void delete(@PathVariable Integer id) {
        Usvajanje u = usvajanjeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usvajanje ne postoji"));

        Pas pas = u.getPas();
        pas.setStatus(Pas.Status.slobodan);
        pasRepository.save(pas);

        usvajanjeRepository.deleteById(id);

        if (usvajanjeRepository.count() == 0) {
            usvajanjeRepository.resetAutoIncrement();
        }
    }
}

