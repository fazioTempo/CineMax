package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "ruolo"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Cliente.class, name = "cliente"),
        @JsonSubTypes.Type(value = Bigliettaio.class, name = "bigliettaio"),
        @JsonSubTypes.Type(value = Proiezionista.class, name = "proiezionista")
})
public abstract class Utente {

    protected String nome;
    protected String cognome;
    protected String username;
    protected String password;

    protected String dataDiNascita;

    @JsonProperty("domicilio")
    protected String luogoDelDomicilio;

    protected int id;
    protected String type; // proiezionista, bigliettaio, cliente

    public Utente(){};

    public Utente(int id, String username, String password, String type) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.type = type;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void logout() {
        // logout logic
    }

//METODI GET
    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getUsername() {
        return username;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
// METODI SET
    public void setId(int id) {
        this.id = id;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }


    public String getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(String dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public String getLuogoDelDomicilio() {
        return luogoDelDomicilio;
    }
    public void setLuogoDelDomicilio(String luogoDelDomicilio) {
        this.luogoDelDomicilio = luogoDelDomicilio;
    }

    // METODI ToString
    @Override
    public String toString() {
        return "Utente{" +
                "id=" + id +
                "Tipo=" + type + "Username=" + username + '}';
    }

}
