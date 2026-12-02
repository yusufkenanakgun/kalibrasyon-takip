package tr.gov.tubitak.kalibrasyon.model;
import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class GecersizDurumGecisiException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public GecersizDurumGecisiException(String message){
        super(message);
    }
    
}