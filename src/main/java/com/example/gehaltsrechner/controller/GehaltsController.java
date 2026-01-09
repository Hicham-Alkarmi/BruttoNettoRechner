package com.example.gehaltsrechner.controller;



import com.example.gehaltsrechner.mitarbeiter.Mitarbeiter;
import com.example.gehaltsrechner.mitarbeiter.MitarbeiterBuilder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class GehaltsController {


    private final List<Mitarbeiter> mitarbeiterListe;

    public GehaltsController(List<Mitarbeiter> mitarbeiterListe) {
        this.mitarbeiterListe = new ArrayList<>(mitarbeiterListe);
    }

    // Formularseite
    @GetMapping("/formular")
    public String zeigeFormular(Model model) {
        model.addAttribute("mitarbeiterListe", mitarbeiterListe);
        return "formular"; //  formular.html
    }


    @GetMapping("/berechne")
    public String berechne(
            @RequestParam String name,
            @RequestParam int alter,
            @RequestParam int kinder,
            @RequestParam String abschluss,
            @RequestParam double grundgehalt,
            @RequestParam String familienstand,
            Model model) {

        Mitarbeiter mitarbeiter = new MitarbeiterBuilder()
                .name(name)
                .alter(alter)
                .kinder(kinder)
                .abschluss(abschluss)
                .grundgehalt(grundgehalt)
                .familienstand(familienstand)
                .build();


        mitarbeiterListe.add(mitarbeiter);


        model.addAttribute("mitarbeiter", mitarbeiter);
        model.addAttribute("netto", mitarbeiter.getNetto());

        return "ergebnis"; // dein ergebnis.html
    }


    @GetMapping("/alle-mitarbeiter")
    public String zeigeAlleMitarbeiter(Model model) {
        model.addAttribute("mitarbeiterListe", mitarbeiterListe);
        return "alle-mitarbeiter"; // dein alle-mitarbeiter.html
    }
}

