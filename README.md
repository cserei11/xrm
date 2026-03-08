## Futtatás

Az alkalmazás futtatása a Docker Compose segítségével egyetlen paranccsal lehetséges. A konténerek tartalmazzák az adatbázist, a Java backendet és az Nginx szerverbe csomagolt Angular frontendet.

** Lépések:**
1. Terminál nyitása a projekt gyökerében (ahol a README.md és a `docker-compose.yml` is található).
2. Következő parancs futtatása az alkalmazás felépítéséhez és elindításához:
   ```bash
   docker-compose up -d --build
    ```
3. Elindulás után az alkamazások a következő URL-eken lesznek elérhetőek:
   - Angular frontend: [http://localhost:4200](http://localhost:4200)
   - Java backend API: [http://localhost:8080](http://localhost:8080)
   - Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

4. Az alkalmazás leállításához és a konténerek eltávolításához a következő parancsot kell futtatni:
   ```bash
   docker-compose down
   ```
   
## Rövid architektúra áttekintés ##
Az alkalmazás három fő komponensből áll:
1. **Adatbázis**: Relációs adatbázis a partnerek és tevékenységek tárolására. A DataSeeder tesztadatokkal tölti fel a rendszert.
2. **Java backend**:
   - REST API architektúra, rétegekre bontva: Controller -> Service -> Repository.
   - Adatok mozgatásához szigorú Entity-DTO szeparációt alkalmaztam.
   - Központosított hibakezelés (GlobalExceptionHandler), amely az adatbázis és üzleti hibákat (pl. duplikáció, inaktív partnerhez való rögzítés) megfelelő HTTP státuszkódokra (409 Conflict, 400 Bad Request) és JSON üzenetekre fordítja.
4. **Angular frontend**:
   - Dockerben Nginx webszerver szolgálja ki.
   - Komponens-alapú felépítés (components, services, models mappaszerkezet).
   - Reactive Forms a szigorú kliensoldali validációkhoz (pl. adószám regex minta).

## Technológiai döntések ##
1. Globális Exception Handler (ControllerAdvice) használata:
    - Indoklás: Nem akartam a Service és Controller rétegeket try-catch blokkokkal teleszemetelni. A központosított hibakezelővel elértem, hogy a frontend mindig egy konzisztens, jól olvasható formátumú ({ timestamp, status, error, message }) hibaüzenetet kapjon, akár Optimistic Locking ütközés, akár Adatintegritási hiba (pl. duplikált adószám) történik.
2. Entitás-DTO szeparáció (Mapperekkel):
   - Indoklás: Ezzel elkerülhető az adatbázis struktúra véletlen kitettsége, könnyen kezelhető a verziózás (Optimistic locking version).
3. Angular Reactive Forms az űrlapokhoz:
   - Indoklás: Lehetővé tette, hogy a bonyolultabb, több regex és custom validációt igénylő mezők (pl. XXXXXXXX-Y-ZZ formátumú adószám) logikáját a TypeScript fájlban tartsam, így a felület tiszta maradt.
4. Docker Compose "Healthcheck" beállítása a DB-nél:
   - Indoklás: A többkonténeres környezetek tipikus "Race Condition" hibáját (amikor a Java backend egy még fel nem állt adatbázisba próbál csatlakozni) küszöböltem ki vele. A backend konténer megvárja, amíg a PostgreSQL egészséges, így stabil lett a fejlesztői indulás.

## Kompromisszumok ##
1. Unit tesztek hiánya:
    - Időhiány miatt nem írtam unit teszteket, ami a kód minőségét és karbantarthatóságát csökkenti.
2. Lapozás és dinamikus rendezés
    - Az időkorlát miatt a backend nem támogatja a lapozást és rendezést, ami nagyobb adatmennyiség esetén teljesítményproblémákhoz vezethet.