## Viikotehtävä 4 - Navigointi Jetpack Composessa


<h>Sovelluksessa käytetään Task-data classia. Datamalliin kuuluu: 
- id
- title
- description
- priority
- dueDate
- done </h>

<h>Sovelluksessa on viisi eri funktiota: 
- addTask: Lisää uuden taskin default tekstillä
- toggleDone - Muuttaa listan ensimmäisen taskin done tilan (true/false)
- filterByDone - Näyttää ainoastaan listan taskit, joiden done-tila on true
- filterDueDate - Järjestää listan dueDaten mukaisesti
- Reset - Palauttaa koko listan alkuperäiseen tilaan </h>

<h>Sovelluksen voi ajaa:
- Android studiossa emulaattorilla tai fyysisellä laitteella
- Asentamalla debug APK Android-laitteeseen</h>

#### Compose-tilanhallinta
<h>Jetpack Compose tilanhallinta tarkoittaa tilaa(state) eli dataa, joka voi muuttua ja siten vaikuttaa UI:in. Esimerkiksi käyttäjä syöte tai datan päivittäminen muuttaa tilaa. Kun tila muuttuu, Compose päivittää UI:in automaattisesti tekemällä recompose vain niille UI-osille, jotka riippuvat kyseistä tilasta. Tämän ansiosta käyttöliittymä pysyy aina synkronissa sovelluksen tilan kanssa. </h>

#### viewModel
<h>ViewModel on parempi parempi tapa säilyttää tila konfiguraatiomuutosten yli (esimerkiksi näytön kääntäminen) kuin pelkkä remember. ViewModel erottaa toimintalogiikan käyttöliittymästä, mikä tekee sovelluksesta selkeämmän ja helpommin testattavan. Lisäksi ViewModel integroituu hyvin muiden Architecture Components -komponenttien kanssa. Remember soveltuu paremmin hetkellisiin UI-tiloihin, esimerkiksi animaatioiden tai väliaikaisten käyttöliittymätilojen hallintaan. </h>

#### MVVM-arkkitehtuuri
<h>MVVM-arkkitehtuuri on suunnittelumalli, joka erottaa sovelluksen eri vastuualueet:
- view - UI ja käyttäjän vuorovaikutus
- viewModel - UI-logiikka ja tilan hallinta
- model - Liiketoimintalogiikka ja data </h>

<h>Arkkitehtuuri malli on hyödyllinen Compose-sovelluksissa, koska UI on reaktiivinen ja päivittyy automaattisesti tilan muuttuessa. Logiikka on erotettu käyttöliittymästä ja on siten myös selkeämpää luettavaa ja testattavaa. </h>

#### StateFlow
<h>StateFlow on tapa hallita sovelluksen tilaa reaktiivisesti. Se ilmoittaa käyttöliittymälle automaattisesti, kun tila muuttuu. Compose-sovelluksissa tämä mahdollistaa UI:n automaattisen päivittymisen ViewModelin tilan perusteella. Compose käyttää collectAsState()-funktiota kuunnellakseen StateFlow-tilaa </h>

#### Navigointi
#
Navigointi JetPack Composessa tarkoittaa siirtymistä eri Composable funktioiden välillä. Navigaatio toimii koodissa reittien eli routes avulla.
<br>

NavController hoitaa navigoinnin ohjaamisen esim. navigate ja back. NavHost määrittelee sovelluksen näkymät ja mikä näkymä avataan ensin.
<br>

Tässä sovelluksessa on kaksi reittiä/routes. Käyttäjä voi siirtyä näkymien välillä TopAppBarissa olevalla painikkeella.
- Home -> tehtävälista/etusivu
- Calendar -> kalenterinäkymä

#
Molemmat screenit käyttävät samaa TaskViewModelia navHostin avulla, joten viewModelia ei luoda uudelleen navigoinnin yhteydessä.
<br>

Molemmat screenit kuuntelevat samaa tilaa StateFlow + collectAsState() avulla. Kun taskiä muokataaan yhdessä screenissä, muutos tulee myös näkyviin toiseen.

#
Kalenteri näytetään aikajärjestyksessä dueDate()-arvon mukaisesti. Päivämäärä on otsikko, jonka alla on kyseiseen päivään sopivat taskit. Kun taskia painetaan, editointi dialogi ilmestyy. Jos DueDate päiväksi kirjoittaa sanan/numeron, jota lista ei ymmärrä, menee kyseinen taski listan viimeiseksi.
<br>

AlertDialogia käytetään sekä addTaskissa että editTaskissä.
- AddTask avautuu painamalla "Add Task" nappia
- EditTask avautuu painamalla olemassa olevaa taskiä joko tehtävälistassa tai kalenterissa<br>

AlertDialogissa taskia voi muokata ja tallentaa tehdyt muutokset, poistaa sekä peruuttaa ilman muutoksia.

<h>[Linkki videoon](https://youtu.be/AefCTx4tn6I)</h>
