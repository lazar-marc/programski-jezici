package rs.ac.singidunum.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usvajanje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate datumUsvajanja;
    private String imeUsvojitelja;
    private String kontakt;

    @ManyToOne
    @JoinColumn(name = "pas_id")
    private Pas pas;

    public Pas getPas() {
        return pas;
    }

    public String getKontakt() {
        return kontakt;
    }

    public String getImeUsvojitelja() {
        return imeUsvojitelja;
    }

    public LocalDate getDatumUsvajanja() {
        return datumUsvajanja;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setDatumUsvajanja(LocalDate datumUsvajanja) {
        this.datumUsvajanja = datumUsvajanja;
    }

    public void setImeUsvojitelja(String imeUsvojitelja) {
        this.imeUsvojitelja = imeUsvojitelja;
    }

    public void setKontakt(String kontakt) {
        this.kontakt = kontakt;
    }

    public void setPas(Pas pas) {
        this.pas = pas;
    }
}
