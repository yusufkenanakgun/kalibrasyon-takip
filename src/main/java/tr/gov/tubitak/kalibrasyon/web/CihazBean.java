package tr.gov.tubitak.kalibrasyon.web;
import jakarta.inject.Named;
import jakarta.inject.Inject;
import jakarta.annotation.PostConstruct;
import java.util.List;
import tr.gov.tubitak.kalibrasyon.model.Cihaz;
import tr.gov.tubitak.kalibrasyon.model.GecersizDurumGecisiException;
import tr.gov.tubitak.kalibrasyon.service.CihazServisi;
import tr.gov.tubitak.kalibrasyon.dto.CihazFormu;
import jakarta.faces.view.ViewScoped;
import java.io.Serializable;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named @ViewScoped
public class CihazBean implements Serializable{

    private static final long serialVersionUID = 1L;

    @Inject
    private CihazServisi cihazServisi;
    private List<Cihaz> cihazlar;

    private CihazFormu yeniForm = new CihazFormu();

    private Long duzenlenenId;
    private CihazFormu duzenlenenForm;

    @PostConstruct
    public void yukle(){
        cihazlar = cihazServisi.tumCihazlar();
    }

    public String kaydet(){
        cihazServisi.cihazEkle(yeniForm);
        globalMesajEkle(FacesMessage.SEVERITY_INFO, "Cihaz eklendi", yeniForm.getSeriNo() + " seri nolu cihaz sisteme eklendi.", true);
        return "cihazlar?faces-redirect=true";
    }

    public String sil(Long id, String seriNo){
        cihazServisi.cihazSil(id);
        globalMesajEkle(FacesMessage.SEVERITY_INFO, "Cihaz silindi", seriNo + " seri nolu cihaz sistemden silindi.",true);
        return "cihazlar?faces-redirect=true";
    }

    public String aktifEt(Long id, String seriNo){
        try{
            cihazServisi.aktifEt(id);
            globalMesajEkle(FacesMessage.SEVERITY_INFO, "Cihaz aktif edildi.", seriNo + " seri nolu cihaz aktif edildi.", true);
        } catch (GecersizDurumGecisiException e) {
            globalMesajEkle(FacesMessage.SEVERITY_ERROR, "Cihaz aktif edilemedi.", e.getMessage(), true);
        }
        return "cihazlar?faces-redirect=true";
    }

    public void duzenlemeyeBasla(Long id, String seriNo){
        CihazFormu geciciForm = cihazServisi.formGetir(id);
        if (geciciForm == null){
            globalMesajEkle(FacesMessage.SEVERITY_WARN, "Cihaz Bulunamadı.", seriNo + " artık sistemde yok, listelenen veri güncel değil. Sayfayı yenileyin.", false);
            return;
        }
        duzenlenenId = id;
        duzenlenenForm = geciciForm;

    }

    public String guncelle(){
        cihazServisi.guncelle(duzenlenenId, duzenlenenForm);
        globalMesajEkle(FacesMessage.SEVERITY_INFO, "Cihaz bilgileri güncellendi.", duzenlenenForm.getSeriNo() + " seri nolu cihaz güncellendi.", true);
        return "cihazlar?faces-redirect=true";
    }

    public void iptal(){
        duzenlenenId = null;
        duzenlenenForm = null;
    }

    private void globalMesajEkle(FacesMessage.Severity seviye, String summary, String detail, boolean keepMessages){
        FacesContext facesContext = FacesContext.getCurrentInstance();
        FacesMessage mesaj = new FacesMessage(seviye, summary, detail);
        facesContext.addMessage(null, mesaj);
        if (keepMessages){
            facesContext.getExternalContext().getFlash().setKeepMessages(true);
        }
    }

    public List<Cihaz> getCihazlar(){ return cihazlar; }
    public CihazFormu getYeniForm(){ return yeniForm; }
    public Long getDuzenlenenId(){ return duzenlenenId; }
    public CihazFormu getDuzenlenenForm(){ return duzenlenenForm; }
}