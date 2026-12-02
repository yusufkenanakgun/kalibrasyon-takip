package tr.gov.tubitak.kalibrasyon.model;

public enum CihazDurumu{
    KALIBRASYON_BEKLIYOR("Kalibrasyon Bekliyor", false),
    KALIBRASYONDA("Kalibrasyonda", false),
    AKTIF("Aktif", true),
    HIZMET_DISI("Hizmet Dışı", true),
    HURDA("Hurda", false);

    private final String etiket;
    private final boolean aktifEdilebilir;

    CihazDurumu(String etiket, boolean aktifEdilebilir){
        this.etiket = etiket;
        this.aktifEdilebilir = aktifEdilebilir;
    }

    public String getEtiket(){ return etiket; }
    public boolean isAktifEdilebilir(){ return aktifEdilebilir; }
}