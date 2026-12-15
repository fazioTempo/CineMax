package service.interfaces;

public interface PasswordServiceInterface {
    String hashPassword(char[] password);
    boolean verificaPassword(char[] password, String hash);
    boolean richiedeAggiornamento(String hash);
}
