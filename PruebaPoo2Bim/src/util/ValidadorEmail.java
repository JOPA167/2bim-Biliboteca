package util;

import java.util.regex.Pattern;

// principio SRP (Single Responsibility
public class ValidadorEmail {

    private static final Pattern PATRON_CORREO =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    //el correo electrónico del usuario debe ser validado.
    public static boolean esValido(String correo) {
        if (correo == null) {
            return false;
        }
        return PATRON_CORREO.matcher(correo.trim()).matches();
    }
}
