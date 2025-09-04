package rs.ac.singidunum.repo;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import rs.ac.singidunum.entity.Usvajanje;


public interface UsvajanjeRepository  extends JpaRepository<Usvajanje,Integer> {
    @Modifying
    @Transactional
    @Query(value = "ALTER TABLE usvajanje AUTO_INCREMENT = 1", nativeQuery = true)
    void resetAutoIncrement();
}
