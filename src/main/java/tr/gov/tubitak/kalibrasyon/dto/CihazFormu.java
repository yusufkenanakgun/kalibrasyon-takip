package tr.gov.tubitak.kalibrasyon.dto;
import java.io.Serializable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public class CihazFormu implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank @Size(max=50) @Pattern(regexp = "^[A-Z\\d-]*$", message = "Sadece büyük harf, rakam ve tire (-) girilebilir.")
    private String seriNo;
    @NotBlank @Size(max=50)
    private String tip;
    @Size(max=100)
    private String marka;
    @Size(max=100)
    private String model;

    public CihazFormu(){ }

    public CihazFormu(String seriNo, String tip, String marka, String model){
        this.seriNo = seriNo;
        this.tip = tip;
        this.marka = marka;
        this.model = model;      
    }

    public String getSeriNo(){ return seriNo; }
    public String getTip(){ return tip; }
    public String getMarka(){ return marka; }
    public String getModel(){ return model; }

    public void setSeriNo(String seriNo){ this.seriNo = seriNo;}
    public void setTip(String tip){ this.tip = tip;}
    public void setMarka(String marka){ this.marka = marka;}
    public void setModel(String model){ this.model = model;}

}