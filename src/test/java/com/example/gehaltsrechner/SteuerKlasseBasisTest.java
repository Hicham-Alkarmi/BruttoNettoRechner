package com.example.gehaltsrechner;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;
import com.example.gehaltsrechner.steuer.SI;
import com.example.gehaltsrechner.steuer.SteuerKlasseBasis;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SteuerKlasseBasisTest {

    @Test
    @DisplayName("bei SI(30% steuersatz) also 10k -> 7k")
    void testnettoRechner() {
        // arrange
        BruttoGehalt bruttoGehalt = mock(BruttoGehalt.class);
        when(bruttoGehalt.getGesamtBruttoGehalt()).thenReturn(10000.0);

        Kinder kinder = mock(Kinder.class);
        when(kinder.kinderSteuerSatz()).thenReturn(0.0);

        SteuerKlasseBasis sb = new SI(bruttoGehalt, kinder);
        // act
        double result = sb.nettoRechner();

        // assert
        assertThat(result).isEqualTo(7000.0);
    }
}
