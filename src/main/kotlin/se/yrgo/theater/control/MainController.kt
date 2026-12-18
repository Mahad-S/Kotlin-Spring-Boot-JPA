package se.yrgo.theater.control

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.ModelAttribute
import se.yrgo.theater.CheckAvailabilityBackingBean
import se.yrgo.theater.data.SeatRepository
import se.yrgo.theater.services.TheaterService
import se.yrgo.theater.services.BookingService

@Controller
class MainController(
    private val theaterService: TheaterService,
    private val bookingService: BookingService,
    private val seatRepository: SeatRepository
) {

    @GetMapping("/")
    fun homePage(model: Model): String {
        model.addAttribute("bean", CheckAvailabilityBackingBean())
        return "seatBooking"
    }

    @PostMapping("/checkAvailability")
    fun checkAvailability(
        @ModelAttribute("bean") bean: CheckAvailabilityBackingBean,
        model: Model
    ): String {

        val seat = seatRepository.findAll().find {
            it.seatNum == bean.selectedSeatNum &&
                    it.seatRow == bean.selectedSeatRow
        }

        bean.result = if (seat == null) {
            "Seat does not exist!"
        } else if (bookingService.isSeatFree(seat)) {
            "Seat is available!"
        } else {
            "Seat is booked!"
        }

        model.addAttribute("bean", bean)
        return "seatBooking"
    }

    @GetMapping("/bootstrap")
    fun createInitialData(model: Model): String {
        val seats = theaterService.createSeats()
        seatRepository.saveAll(seats)
        return homePage(model)
    }
}
