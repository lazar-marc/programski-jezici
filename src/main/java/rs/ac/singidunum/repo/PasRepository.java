package rs.ac.singidunum.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.ac.singidunum.entity.Pas;

import java.util.List;

@Repository
public interface PasRepository extends JpaRepository<Pas, Integer> {
    List<Pas> findByDeletedFalse();

}
