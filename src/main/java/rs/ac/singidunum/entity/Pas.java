package rs.ac.singidunum.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="pas")
@NoArgsConstructor
public class Pas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(nullable = false)
    private String ime;

    @Column(nullable = false)
    private String rasa;

    @Column(nullable = false)
    private Integer starost;

    @Column(nullable = false)
    private String opis;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.slobodan;  // ENUM: slobodan, usvojen
    private boolean deleted = false;

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public enum Status {
        slobodan,
        usvojen
    }
    public Integer getId() { return id; }
    public String getIme() { return ime; }
    public String getRasa() { return rasa; }
    public Integer getStarost() { return starost; }
    public String getOpis() { return opis; }
    public Status getStatus() { return status; }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setRasa(String rasa) {
        this.rasa = rasa;
    }

    public void setStarost(Integer starost) {
        this.starost = starost;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
