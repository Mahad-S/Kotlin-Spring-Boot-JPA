
package se.yrgo.theater.control

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.ModelAttribute
import se.yrgo.theater.CheckAvailabilityBackingBean
import se.yrgo.theater.services.TheaterService
import se.yrgo.theater.services.BookingService

@Controller
class MainController(
    private val theaterService: TheaterService,
    private val bookingService: BookingService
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

        val seat = theaterService.find(
            bean.selectedSeatNum,
            bean.selectedSeatRow
        )

        bean.result = if (seat == null) {
            "Platsen finns inte!"
        } else if (bookingService.isSeatFree(seat)) {
            "Platsen är ledig!"
        } else {
            "Platsen är bokad!"
        }

        model.addAttribute("bean", bean)
        return "seatBooking"
    }
}
