package tr.gov.tubitak.kalibrasyon.service;
import jakarta.ejb.Stateless;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.EntityManager;
import java.util.List;
import tr.gov.tubitak.kalibrasyon.model.Cihaz;
import tr.gov.tubitak.kalibrasyon.dto.CihazFormu;

@Stateless
public class CihazServisi{

    @PersistenceContext
    private EntityManager em;

    public List<Cihaz> tumCihazlar(){
        return em.createQuery("SELECT c FROM Cihaz c ORDER BY c.seriNo", Cihaz.class).getResultList();
    }

    public void cihazEkle(CihazFormu cihazFormu) {
        if (cihazFormu == null) {
            throw new IllegalArgumentException("cihazFormu null olamaz");
        }

        Cihaz cihaz = new Cihaz(
            cihazFormu.getSeriNo(),
            cihazFormu.getTip(),
            cihazFormu.getMarka(),
            cihazFormu.getModel()
        );
        em.persist(cihaz);
    }

    public void cihazSil(Long id){    
        Cihaz silinecekCihaz = em.find(Cihaz.class, id);
        if (silinecekCihaz != null){
            em.remove(silinecekCihaz);
        }
    }

    public void aktifEt(Long id){
        Cihaz aktifEdilecekCihaz = em.find(Cihaz.class, id);
        if (aktifEdilecekCihaz != null){
            aktifEdilecekCihaz.aktifEt();
        }
    }

    public CihazFormu formGetir(Long id){
        Cihaz cihaz = em.find(Cihaz.class, id);
        if (cihaz == null){
            return null;
        }
        return new CihazFormu(
            cihaz.getSeriNo(),
            cihaz.getTip(),
            cihaz.getMarka(),
            cihaz.getModel()
        );
    }

    public void guncelle(Long id, CihazFormu cihazFormu){
        Cihaz guncellenecek = em.find(Cihaz.class, id);
        if (guncellenecek == null){
            throw new IllegalArgumentException("cihaz null olamaz");
        }
        if (cihazFormu == null) {
            throw new IllegalArgumentException("cihazFormu null olamaz");
        }
        guncellenecek.bilgileriGuncelle(
            cihazFormu.getSeriNo(),
            cihazFormu.getTip(),
            cihazFormu.getMarka(),
            cihazFormu.getModel()
        );
    }

}