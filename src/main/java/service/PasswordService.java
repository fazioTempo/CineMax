package service;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import service.interfaces.PasswordServiceInterface;

/** Crea e verifica hash Argon2id; non cifra né conserva le password in chiaro. */
public class PasswordService implements PasswordServiceInterface {

    // OWASP raccomanda almeno 19 MiB, 2 iterazioni e parallelismo 1 per Argon2id.
    private static final int ITERAZIONI = 2;
    private static final int MEMORIA_KIB = 19 * 1024;
    private static final int PARALLELISMO = 1;

    private final Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

    /**
     * Genera un hash PHC autosufficiente (include algoritmo, parametri e salt).
     * L'array passato dal chiamante non viene modificato; la copia locale viene azzerata.
     */
    public String hashPassword(char[] password) {
        validaPassword(password);
        char[] copia = password.clone();
        try {
            return argon2.hash(ITERAZIONI, MEMORIA_KIB, PARALLELISMO, copia);
        } finally {
            argon2.wipeArray(copia);
        }
    }

    /** Verifica una password senza conservarla e senza lanciare errori per hash malformati. */
    public boolean verificaPassword(char[] password, String hash) {
        if (password == null || password.length == 0 || hash == null || hash.isBlank()) return false;
        char[] copia = password.clone();
        try {
            return argon2.verify(hash, copia);
        } catch (IllegalArgumentException e) {
            return false;
        } finally {
            argon2.wipeArray(copia);
        }
    }

    /** Indica se un hash va aggiornato dopo una verifica riuscita. */
    public boolean richiedeAggiornamento(String hash) {
        if (hash == null || hash.isBlank()) return true;
        try {
            return argon2.needsRehash(hash, ITERAZIONI, MEMORIA_KIB, PARALLELISMO);
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    private void validaPassword(char[] password) {
        if (password == null || password.length == 0) {
            throw new IllegalArgumentException("La password non può essere vuota");
        }
    }
}
