package tr.gov.tubitak.kalibrasyon.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import java.io.Serializable;

@Entity @Table(name="cihaz", uniqueConstraints = @UniqueConstraint(name = "uk_cihaz_seri_no", columnNames = "seriNo"))
public class Cihaz implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(nullable = false)
    private String seriNo;
    @Column(nullable = false)
    private String tip;
    private String marka;
    private String model;
    @Column(nullable = false) @Enumerated(EnumType.STRING)
    private CihazDurumu durum = CihazDurumu.KALIBRASYON_BEKLIYOR;

    protected Cihaz(){ }

    public Cihaz(String seriNo, String tip, String marka, String model){
        bilgileriGuncelle(seriNo, tip, marka, model);
    }

    public void bilgileriGuncelle(String seriNo, String tip, String marka, String model){
        this.seriNo = seriNo;
        this.tip = tip;
        this.marka = marka;
        this.model = model;
    }

    public void aktifEt(){
        if (!durum.isAktifEdilebilir()){
            throw new GecersizDurumGecisiException(this.seriNo + " seri numaralı cihaz '" + this.durum.getEtiket() + "' durumunda olduğu için aktif edilemez.");
        }
        this.durum = CihazDurumu.AKTIF;
    }

    public Long getId(){ return id; }
    public String getSeriNo(){ return seriNo; }
    public String getTip(){ return tip; }
    public String getMarka(){ return marka; }
    public String getModel(){ return model; }
    public CihazDurumu getDurum(){ return durum; }
    
}