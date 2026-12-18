1. ### MainController och Spring MVC

1) MainController ansvarar för att hantera användarens förfrågningar. Den kopplar ihop modellen, vyn och tjänsterna.  
   1\. Modellen(Model) skickar information från controllern till vyn.  
   2.Vyn (Thymeleaf) visar webbsidan och bokningsformuläret för användaren.  
   3.TheaterService hittar den valda platsen, medan BookingService kontrollerar om platsen är ledig.  
     
2) När användaren skickar formuläret kontrollerar MainController vilken plats som valts. TheaterService hittar platsen och BookingService kollar om den är ledig. Sedan visas resultatet på sidan.

###        2\. Kotlin jämfört med Java

1) I projektet används konstruktorer direkt i klasser som MainController, vilket gör koden kortare.   
   Vi hade kunnat använda en data class för Seat i första övningen för att slippa skriva extra kod för exempelvis getters och toString().  
   Nullsäkerhet: I TheaterService kan find() returnera Seat? om platsen inte hittas.  
     
 


###        3\. Förbättra find()-funktionen

1) Om platsen inte finns kan programmet få ett fel för att funktionen förväntar sig att hitta en plats.  
2) fun find(seatNum: Int, seatRow: Char): Seat? {  
    return seats.find {  
    it.seatNum \== seatNum && it.seatRow \== seatRow  
    }   
   }  
     
3) MainController påverkas för att den måste kontrollera om resultatet är null innan den använder platsen.  
4) val seat \= theaterService.find(  
    bean.selectedSeatNum,  
    bean.selectedSeatRow  
    )  
    bean.result \= if (seat \== null) {  
    "Seat does not exist\!"   
   } else if (bookingService.isSeatFree(seat)) {  
    "Seat is available\!" }   
   else { "Seat is booked" }  
   

1. ### Seat och SeatRepository

1) Seat representerar en plats i teatern och innehåller information som rad, platsnummer och pris. SeatRepository används för att spara och hämta platser. Hibernate kopplar ihop klassen med databasen.  
2) Hibernate använder informationen i Seat för att skapa och hantera tabellen i databasen. SeatRepository använder Hibernate för att spara nya platser och hämta befintliga platser.

   ### 2\. Nullsäkerhet i Kotlin och JPA

*  Nullable kan vara null, medan non-nullable alltid måste ha ett värde. I Seat.kt är id nullable (Long?).

* ID börjar som null eftersom databasen skapar ett ID när platsen sparas.

*  I MainController.kt kontrollerar vi om seat är null. Om platsen inte hittas visas meddelandet "Seat does not exist\!".

    3\. Skapa initial data

*  Information om platserna: Kommer från TheaterService, där createSeats() skapar alla platser.   
*  saveAll(): seatRepository.saveAll(seats) sparar alla platser i databasen.  
    
*  Databasen: Hibernate sköter sparandet och skapar ID för platserna.  
    
*  homePage(model): Visar startsidan igen efter att platserna har sparats.

4\. Hämta platser från databasen

* fun findBySeatRow(seatRow: Char): List\<Seat\>  
* Den läser metodnamnet och förstår att den ska söka efter platser där seatRow matchar värdet som skickas in.

### 5\. Vanlig klass eller data class?

En vanlig klass passar bättre för JPA eftersom Hibernate behöver kunna hantera objektens ID och ändringar i databasen.

 Två egenskaper hos data class som kan skapa problem är:   
1\. equals() och hashCode() genereras automatiskt och kan ge problem när ID ändras efter att objektet sparats, eftersom objektet då får en ny hashkod och kan "tappas bort" i samlingar som Set eller i Hibernates cache.

 2\. toString() genereras automatiskt och kan orsaka problem om entiteten har relationer till andra entiteter.

### 6\. Databasgenererade ID:n

1\. @Id markerar att fältet är entitetens unika ID. @GeneratedValue säger att databasen ska skapa ID:t automatiskt. 

2\. ID:t får sitt värde när platsen sparas i databasen.

 3\. ID deklareras som Long? för att det börjar som null innan databasen har   
skapat ett ID.  
