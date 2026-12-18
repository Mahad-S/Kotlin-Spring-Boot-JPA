
package se.yrgo.theater.services

import org.springframework.stereotype.Service
import se.yrgo.theater.domain.Seat

@Service
class TheaterService {

    private val seats = mutableListOf<Seat>()

    init {
        for (row in 'A'..'O') {
            for (num in 1..36) {
                val price = if (row <= 'C') 200 else 150
                val description = "Rad $row, plats $num"

                seats.add(
                    Seat(row, num, price, description)
                )
            }
        }
    }

    fun find(seatNum: Int, seatRow: Char): Seat? {
        return seats.find {
            it.seatNum == seatNum && it.seatRow == seatRow
        }
    }
}
