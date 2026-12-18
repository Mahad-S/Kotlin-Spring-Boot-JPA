package se.yrgo.theater.services

import org.springframework.stereotype.Service
import se.yrgo.theater.domain.Seat

@Service
class TheaterService {

    fun createSeats(): List<Seat> {
        val seats = mutableListOf<Seat>()

        for (row in 'A'..'O') {
            for (num in 1..36) {
                val price = if (row <= 'C') 200 else 150
                val description = "Rad $row, plats $num"

                seats.add(
                    Seat(
                        seatRow = row,
                        seatNum = num,
                        price = price,
                        description = description
                    )
                )
            }
        }

        return seats
    }

    fun find(seatNum: Int, seatRow: Char): Seat? {
        return createSeats().find {
            it.seatNum == seatNum && it.seatRow == seatRow
        }
    }
}
