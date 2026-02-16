package aplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class generarpass {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.err.println("                         ");
        System.out.println("Contraseña generada : ");
        System.out.println(encoder.encode("admi"));
    }

}
