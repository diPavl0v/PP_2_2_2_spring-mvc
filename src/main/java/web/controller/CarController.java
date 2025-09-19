package web.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.service.CarService;

@Controller
@RequestMapping("/cars")
public class CarController {
    private final CarService svc;
    public CarController(CarService svc){ this.svc = svc; }

    @GetMapping
    public String list(@RequestParam(value="count", required=false) Integer count, Model model){
        var cars = (count==null || count>=5) ? svc.getAll() : svc.getCars(count);
        model.addAttribute("cars", cars);
        return "cars";
    }
}