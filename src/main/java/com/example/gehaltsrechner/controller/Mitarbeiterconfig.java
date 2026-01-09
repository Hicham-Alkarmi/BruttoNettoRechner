package com.example.gehaltsrechner.controller;

import com.example.gehaltsrechner.mitarbeiter.Mitarbeiter;
import com.example.gehaltsrechner.mitarbeiter.MitarbeiterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class Mitarbeiterconfig {

    @Bean
    public List<Mitarbeiter> mitarbeiterListe() {
        List<Mitarbeiter> liste = new ArrayList<>();

        liste.add(new MitarbeiterBuilder()
                .name("muneeb")
                .alter(34)
                .kinder(0)
                .abschluss("Bachelor")
                .grundgehalt(10000)
                .familienstand("verheiratet")
                .build());
        liste.add(new MitarbeiterBuilder()
                .name("muneeb")
                .alter(34)
                .kinder(0)
                .abschluss("Bachelor")
                .grundgehalt(10000)
                .familienstand("ledig")
                .build());


        return liste;
    }
}

