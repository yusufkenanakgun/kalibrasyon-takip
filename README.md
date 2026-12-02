# kalibrasyon-takip

Kalibrasyon ve test cihazı takip sistemi. Jakarta EE 11 uygulaması, WAR olarak WildFly'a deploy edilir.

## Yığın

| Katman | Teknoloji |
|---|---|
| Uygulama sunucusu | WildFly 42.0.0.Final (Jakarta EE 11) |
| Sunum | Jakarta Faces 4.1 (Mojarra 4.1.13) |
| Bağımlılık enjeksiyonu | CDI 4.1 (Weld) |
| İş katmanı | EJB — `@Stateless`, konteyner yönetimli transaction |
| Kalıcılık | Jakarta Persistence 3.2 / Hibernate ORM 7.4 |
| Veritabanı | PostgreSQL 17 |
| Derleme | Maven 3.9 / JDK 21 |

## Çalıştırma

Veritabanı:

```
docker start kalibrasyon-db
```

Derleme ve deploy:

```
mvn clean package
copy target\kalibrasyon-takip.war %WILDFLY_HOME%\standalone\deployments\
```

`%WILDFLY_HOME%\bin\standalone.bat` ile sunucuyu başlat, ardından:
`http://localhost:8080/kalibrasyon-takip/cihazlar.xhtml`

DataSource `java:jboss/datasources/KalibrasyonDS` adıyla `standalone.xml` içinde tanımlıdır.

## Dokümanlar

- [Karar günlüğü](docs/karar-gunlugu.md) — her mimari seçimin gerekçesi, alternatifi ve ödünleşimi

---

> Bu README bir iskelettir. Mimari anlatımı, gereksinim listesi ve izlenebilirlik matrisi eklenecek.
