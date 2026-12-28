package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Persistenza dei soli hash Argon2id, associati all'ID dell'utente. */
public class PasswordRepository {

    private static final TypeReference<Map<Integer, String>> TIPO_MAPPATURA = new TypeReference<>() {};

    private final Path file;
    private final ObjectMapper objectMapper = new ObjectMapper();

    /** @param path percorso del JSON destinato agli hash, per esempio "data/password.json" */
    public PasswordRepository(String path) {
        this(Path.of(Objects.requireNonNull(path, "Il percorso del file è obbligatorio")));
    }

    public PasswordRepository(Path file) {
        this.file = Objects.requireNonNull(file, "Il percorso del file è obbligatorio");
    }

    /** Restituisce l'hash dell'utente oppure {@code null} se non è stato registrato. */
    public synchronized String getHashPassword(int idUtente) throws IOException {
        validaId(idUtente);
        return leggiHash().get(idUtente);
    }

    /** Inserisce o sostituisce l'hash dell'utente. Accetta esclusivamente hash PHC Argon2id. */
    public synchronized void salvaHashPassword(int idUtente, String hash) throws IOException {
        validaId(idUtente);
        if (hash == null || !hash.startsWith("$argon2id$")) {
            throw new IllegalArgumentException("È richiesto un hash Argon2id, non una password in chiaro");
        }

        Map<Integer, String> hashPerUtente = leggiHash();
        hashPerUtente.put(idUtente, hash);
        scriviHash(hashPerUtente);
    }

    private Map<Integer, String> leggiHash() throws IOException {
        if (!Files.exists(file)) return new LinkedHashMap<>();
        Map<Integer, String> hashPerUtente = objectMapper.readValue(file.toFile(), TIPO_MAPPATURA);
        if (hashPerUtente == null) throw new IOException("Il file degli hash password contiene null");
        for (Map.Entry<Integer, String> entry : hashPerUtente.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null
                    || !entry.getValue().startsWith("$argon2id$")) {
                throw new IOException("Il file contiene un record hash non valido");
            }
        }
        return new LinkedHashMap<>(hashPerUtente);
    }

    private void scriviHash(Map<Integer, String> hashPerUtente) throws IOException {
        Path cartella = file.toAbsolutePath().getParent();
        if (cartella != null) Files.createDirectories(cartella);

        Path temporaneo = Files.createTempFile(cartella, "password-", ".tmp");
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(temporaneo.toFile(), hashPerUtente);
            try {
                Files.move(temporaneo, file, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException atomicMoveNonSupportato) {
                Files.move(temporaneo, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporaneo);
        }
    }

    private void validaId(int idUtente) {
        if (idUtente < 0) throw new IllegalArgumentException("L'ID utente non può essere negativo");
    }
}
