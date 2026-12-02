# Karar Günlüğü

Her teknoloji/desen seçiminde dört satır. Günde 10 dk. Altı hafta sonunda bu dosya mülakat cevap bankası olur.

Şablon:

```
## G<gün> — <karar başlığı>
- **Ne seçtim:**
- **Neden:**
- **Alternatifi:**
- **Ödünleşimi (neyi kaybettim):**
```

---

## G1 — Uygulama sunucusu: WildFly (gömülü Tomcat değil)
- **Ne seçtim:** WildFly 3x, WAR'ı harici sunucuya deploy.
- **Neden:** İlan "JBoss/WildFly" diyor; EJB ve JTA gibi kalemler tam profil gerektiriyor, Tomcat'te yok.
- **Alternatifi:** Spring Boot + gömülü Tomcat.
- **Ödünleşimi:** Daha yavaş geri besleme döngüsü (her değişiklikte deploy), daha ağır kurulum. Karşılığında ilandaki yığının birebir karşılığı.

## (G2) — EJB vs CDI + @Transactional
- **Ne seçtim:** CihazBean adında @RequestScoped olan bir CDI Bean im var. Buna ek katman olarak @Stateless olarak CihazServisi oluşturdum ve EJB nin transactional varsayılan niteliği REQUIRED ı kullanarak veri yükleme güncelleme vs. işlerini bu katmanda kullandım. 
- **Neden:** Öncelikle ilan EJB istediği için özellikle ekledim bu katmanı. EJB nin @Transactional da olmayan bazı yetenekleri var. Örnek havuzu, örnek başına tek thread gibi. Ayrıca @Asynchronous, @Schedule, @RolesAllowed vs. de buraya özgü.
- **Alternatifi:** CDI + @Transactional kullanabilirdim EJB zorunlu değildi.
- **Ödünleşimi:** Sunuvu bağımlılığı - EJB tam profil ister. Ve kullanmadığım yetenek havuzunu ekstradan yüklemiş oldum.

## G2 — 
- **Ne seçtim:**
- **Neden:**
- **Alternatifi:**
- **Ödünleşimi:**

## G2 — 
- **Ne seçtim:**
- **Neden:**
- **Alternatifi:**
- **Ödünleşimi:**