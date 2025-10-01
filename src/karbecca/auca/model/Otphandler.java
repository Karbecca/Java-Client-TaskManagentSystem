package karbecca.auca.model;

import java.io.Serializable;
import javax.persistence.*;
import lombok.Data;

/**
 *
 * @author karbecca
 */
@Entity
@Table(name="Otp")
@Data
public class Otphandler implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer otp_id;
    
    private String otp_string;
    private String email;


    public Otphandler() {
    }

    public Otphandler(String otp_string, String email) {
        this.otp_string = otp_string;
        this.email = email;
    }
}