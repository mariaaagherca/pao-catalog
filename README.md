# Catalog Școlar - Proiect OOP

## Descriere

Proiectul reprezintă o aplicație de tip catalog școlar, realizată în Java, care permite gestionarea studenților, materiilor, profesorilor, notelor și absențelor.

Aplicația este interactivă (rulează în consolă) și permite utilizatorului să introducă date și să execute diverse operații printr-un meniu.

---

## Funcționalități implementate

În aplicație se pot face următoarele acțiuni:

1. Adăugare student
2. Adăugare materie
3. Înscriere student la o materie
4. Adăugare notă pentru un student
5. Adăugare absență
6. Afișarea tuturor studenților (cu detalii complete)
7. Căutare student după nume
8. Sortare studenți după medie
9. Afișare top 3 studenți
10. Afișare materii (împreună cu profesorii aferenți)
11. Adăugare profesor și asociere la materie
12. Creare grupă
13. Adăugare student existent într-o grupă
14. Afișare grupe și studenții din ele
15. Afișare profesori și materiile pe care le predau

---

## Clase folosite

Aplicația conține următoarele clase principale:

* Persoana (clasă abstractă)
* Student
* Profesor
* Materie
* Nota
* Evaluare
* Absenta
* Grupa
* Inscriere

---

## Organizare OOP

* Am folosit moștenire:
  `Persoana → Student` și `Persoana → Profesor`

* Clasa `Persoana` este abstractă și definește comportament comun

* Clasa `Nota` este imutabilă (atribute finale, fără setteri)

* Am suprascris metode precum:

    * `toString()`
    * `equals()`
    * `hashCode()`

* Clasa `Student` implementează `Comparable` pentru sortare după medie

---

## Colecții utilizate

* `Map` pentru:

    * stocarea studenților
    * stocarea materiilor
    * stocarea grupelor

* `List` pentru:

    * note
    * absențe
    * înscrieri
    * profesori (în cadrul unei materii)

---

## Servicii

Am separat logica în clase de tip service:

* StudentService
* MaterieService
* CatalogService
* GrupaService

Toate sunt implementate ca Singleton.

---

## Tratarea erorilor

Am folosit excepții custom:

* StudentNotFoundException
* MaterieNotFoundException
* NotaInvalidaException

Acestea sunt tratate în clasa Main, astfel încât aplicația nu se oprește la apariția unei erori.

---

## Observații

* O materie poate avea mai mulți profesori
* Relația profesor → materii este obținută prin procesare (nu este stocată direct)
* Aplicația validează inputul și previne situații incorecte (ex: notă fără înscriere)

---

## Structură proiect

```
com.pao.proiect.catalog/
├── domain/
├── service/
├── exception/
└── Main.java
```

---

## Concluzie

Proiectul respectă cerințele etapei I și implementează conceptele de bază OOP într-un mod coerent.
Aplicația este funcțională, stabilă și poate fi extinsă ulterior (de exemplu, cu persistenta datelor în baza de date).
