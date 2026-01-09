package com.example.gehaltsrechner;

import com.example.gehaltsrechner.abschluss.MitarbeiterAbschluss;
import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BruttoGehaltTest {

    @Test
    @DisplayName("bei 10k bekommt man gesamt Brutto von 12k")
    void testBruttoGehalt() {
        // arrange
        double grundgehalt = 10000.0;

        MitarbeiterAbschluss mitarbeiterabschluss = mock(MitarbeiterAbschluss.class);
        when(mitarbeiterabschluss.getBonus()).thenReturn(0.2);

        BruttoGehalt bruttoGehalt = new BruttoGehalt(mitarbeiterabschluss, grundgehalt);

        // act
        double result =bruttoGehalt.getGesamtBruttoGehalt();

        // assert
        assertThat(result).isEqualTo(12000.0);

    }
}
