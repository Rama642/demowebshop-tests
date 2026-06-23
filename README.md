# DemoWebShop – Okvir za automatsko testiranje

Okvir za funkcionalno testiranje web aplikacije [DemoWebShop (Tricentis)](https://demowebshop.tricentis.com/) izgrađen na Selenium WebDriver + Java + TestNG + Extent Reports.

---

## Sadržaj

- [Korišteni alati](#korišteni-alati)
- [Napredne tehnike](#napredne-tehnike)
- [Testni slučajevi](#testni-slučajevi)
- [Preduvjeti za pokretanje](#preduvjeti-za-pokretanje)
- [Konfiguracija](#konfiguracija)
- [Pokretanje testova](#pokretanje-testova)
- [Cross-Browser testiranje](#cross-browser-testiranje)
- [Izvještaji](#izvještaji)
- [Page Object Model](#page-object-model)

---

## Korišteni alati

| Alat / Biblioteka       | Verzija | Svrha                                        |
|-------------------------|---------|----------------------------------------------|
| Java                    | 11+     | Programski jezik                             |
| Selenium WebDriver      | 4.15.0  | Automatizacija preglednika                   |
| WebDriverManager        | 5.6.3   | Automatsko preuzimanje i postavljanje drivera |
| TestNG                  | 7.8.0   | Test runner, anotacije, testne svite         |
| ExtentReports (Spark)   | 5.1.1   | Interaktivni HTML izvještaji o testovima     |
| Log4j2                  | 2.21.1  | Logiranje tijeka testova u konzolu i datoteku |
| Apache Maven            | 3.8+    | Build alat i upravljanje ovisnostima         |

---

## Napredne tehnike

- ✅ **Page Object Model (POM)** – svaka stranica aplikacije ima vlastitu Java klasu; testna logika je odvojena od UI lokacija
- ✅ **WebDriverManager** – automatski preuzima ispravnu verziju ChromeDriver / GeckoDriver / EdgeDriver, bez ručnog postavljanja
- ✅ **Explicit Waits** – `WebDriverWait` s `ExpectedConditions` umjesto `Thread.sleep()`
- ✅ **Implicit Waits** – globalni timeout za pronalazak DOM elemenata
- ✅ **Cross-Browser Testing** – podrška za Chrome, Firefox i Edge parametrizacijom kroz Maven i TestNG
- ✅ **Extent Reports** – HTML izvještaj s opisima testnih koraka, statusom i screenshotima
- ✅ **Screenshot na neuspjehu** – Base64 screenshot automatski ugrađen u izvještaj pri svakom padu testa
- ✅ **ThreadLocal WebDriver** – thread-safe instanciranje WebDrivera za paralelno izvršavanje
- ✅ **Singleton ConfigReader** – centralizirano čitanje konfiguracije iz `config.properties`
- ✅ **Fluent API** – metode vraćaju `this` za lančanje poziva bez međuspremišnih varijabli
- ✅ **OOP** – nasljeđivanje (`BasePage`, `BaseTest`), enkapsulacija UI logike, polimorfizam
- ✅ **Log4j2** – strukturirani zapisi u konzolu i rotacijsku log datoteku
- ✅ `.gitignore` – isključeni build outputi, IDE datoteke i generirani logovi

---

## Testni slučajevi

| ID     | Klasa          | Opis                                                    |
|--------|----------------|---------------------------------------------------------|
| TC001  | LoginTest      | Uspješna prijava s ispravnim korisničkim podacima       |
| TC002  | LoginTest      | Prijava s krivom lozinkom – prikazuje se poruka greške  |
| TC003  | LoginTest      | Prijava s praznim email poljem – validacija obrasca     |
| TC004  | LoginTest      | Odjava nakon uspješne prijave                           |
| TC005  | RegisterTest   | Slanje praznog registracijskog obrasca – validacija     |
| TC005b | RegisterTest   | Registracija s nepodudarnim lozinkama – greška          |
| TC006  | HomePageTest   | Učitavanje početne stranice – logo, linkovi, naslov     |
| TC007  | HomePageTest   | Navigacijske kategorije prisutne u top meniju           |
| TC008  | SearchTest     | Pretraga za "laptop" vraća barem jedan rezultat         |
| TC009  | SearchTest     | Pretraga za nepostojećim pojmom – poruka "nema rezultata" |
| TC010  | CartTest       | Dodavanje proizvoda u košaricu – artikl vidljiv na /cart |
| TC011  | CartTest       | Stranica /cart je dostupna i ispravno se učitava        |
| TC012  | ProductTest    | Stranica proizvoda prikazuje naziv, cijenu i gumb       |

---

## Preduvjeti za pokretanje

### 1. Instalirani alati

**Java JDK 11+**
```bash
java -version
```

**Apache Maven 3.8+**
```bash
mvn -version
```

**Google Chrome** (ili Firefox / Edge za cross-browser testiranje)  
Odgovarajući driver preuzima se automatski putem WebDriverManagera – nije potrebno ništa ručno instalirati.

### 2. Testni korisnički račun

Testovi **TC001** i **TC004** zahtijevaju postojeći korisnički račun na DemoWebShopu.

1. Otvori https://demowebshop.tricentis.com/register
2. Registriraj račun s email adresom i lozinkom po izboru
3. Upiši te podatke u konfiguracijsku datoteku (vidi poglavlje [Konfiguracija](#konfiguracija))

---

## Konfiguracija

Sve postavke nalaze se u `src/test/resources/config.properties`.  
Datoteku je potrebno prilagoditi prije prvog pokretanja:

```properties
# URL aplikacije
base.url=https://demowebshop.tricentis.com/

# Preglednik: chrome | firefox | edge
browser=chrome

# Podaci registriranog korisnika (za login testove)
valid.email=tvoj-email@example.com
valid.password=TvojaLozinka123!

# Podaci koji ne postoje u sustavu (za negativne testove)
invalid.email=notregistered@example.com
invalid.password=WrongPass999

# Ključne riječi za testove pretrage
search.keyword.valid=laptop
search.keyword.invalid=zzxxyy123nonexistent

# URL testnog proizvoda
product.url=https://demowebshop.tricentis.com/simple-computer

# Timeoutovi (sekunde)
implicit.wait=5
explicit.wait=10
page.load.timeout=30
```

---

## Pokretanje testova

### Svi testovi s podrazumijevanim preglednikom (Chrome)
```bash
mvn clean test
```

### Samo jedna testna klasa
```bash
mvn clean test -Dtest=LoginTest
```

### Jedan specifičan testni slučaj
```bash
mvn clean test -Dtest=LoginTest#testValidLogin
```

### Pokretanje s drugačijim preglednikom
```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
```

---

## Cross-Browser testiranje

Preglednik se određuje prema sljedećem redoslijedu prioriteta (od najvećeg prema najnižem):

```
1. Maven command line:   -Dbrowser=firefox
2. testng.xml:           <parameter name="browser" value="chrome"/>
3. config.properties:    browser=chrome
```

Za istovremeno pokretanje testova na dva preglednika, koriste se dva terminala:

```bash
# Terminal 1 – Chrome
mvn clean test -Dbrowser=chrome

# Terminal 2 – Firefox
mvn clean test -Dbrowser=firefox
```

---

## Izvještaji

### HTML izvještaj (Extent Reports)

Nakon završetka testiranja, interaktivni HTML izvještaj automatski se generira na:

```
test-output/ExtentReport.html
```

Izvještaj sadrži: status svakog testa, opis testnih koraka, poruke grešaka te screenshot ugrađen direktno u stranicu pri svakom neuspjehu.

### Log datoteka

```
test-output/logs/automation.log
```

### Screenshots neuspjelih testova  - ostavio sam prijemjere AddCart koji je padao zbog tipa procesora, (kako bi test ponovo pao samo treba promjeniti u ProductPage-u PRODUCT_PROCESSOR id)

```
test-output/screenshots/
```

---

## Page Object Model

Svaka stranica aplikacije implementirana je kao zasebna klasa koja nasljeđuje apstraktnu klasu `BasePage`. `BasePage` enkapsulira sve ponavljajuće radnje s preglednikom:

- **Explicit Waits** – čekanje na vidljivost, klikabilnost i prisustvo elemenata
- **Zajedničke akcije** – `click()`, `type()`, `getText()`, `isElementDisplayed()`
- **JavaScript pomocnici** – `jsClick()`, `scrollToElement()`

Testovi komuniciraju isključivo s metodama page klasa, nikad izravno sa Seleniumom:

```java
// Primjer – test prijave
LoginPage login = loginPage().open(config.getBaseUrl());
HomePage  home  = login.loginWith("korisnik@email.com", "Lozinka123!");
Assert.assertTrue(home.isLoggedIn());
```

Na isti način nasljeđuje i apstraktna klasa `BaseTest`, koja svim testnim klasama pruža automatsku inicijalizaciju WebDrivera, postavljanje Extent Reporta i snimanje screenshota pri padu testa.

---

## Autor

Projekt izrađen u sklopu laboratorijskih vježbi iz kolegija Metode i tehnike testiranja programske podrške.  
Ciljana aplikacija: https://demowebshop.tricentis.com/
