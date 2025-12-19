/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Modelo.Vacuna;
import java.util.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VacunaController {

    @GetMapping("/disponibles")
    public String mostrarDisponibles(Model model) {

        List<Vacuna> lista = new ArrayList<>();

        lista.add(new Vacuna("Pfizer", "PF-2024-A1", 120));
        lista.add(new Vacuna("Moderna", "MD-2024-B3", 85));
        lista.add(new Vacuna("AstraZeneca", "AZ-2024-C7", 41));
        lista.add(new Vacuna("Sinovac", "SC-2024-Z9", 230));

        model.addAttribute("vacunas", lista);

        return "disponibles";  // archivo disponibles.html
    }
}
