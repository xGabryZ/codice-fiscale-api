package com.example.codice_fiscale_api.service;
import com.example.codice_fiscale_api.exception.InvalidCodiceFiscaleException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;

@Service
public class CodiceFiscaleService {
    private static final String CF_PATTERN = "^[A-Z]{6}[0-9]{2}[A-EHLMPRST][0-9]{2}[A-Z0-9]{4}[A-Z]$";

    public PersonaInfo calcolaDati(String codiceFiscale) {
        if (codiceFiscale == null || !codiceFiscale.toUpperCase().matches(CF_PATTERN)) {
            throw new InvalidCodiceFiscaleException("Formato del codice fiscale non valido");
        }

        String annoStr = codiceFiscale.substring(6, 8);
        char meseChar = codiceFiscale.charAt(8);
        String giornoStr = codiceFiscale.substring(9, 11);

        int anno = Integer.parseInt(annoStr);
        anno += (anno >= 0 && anno <= 29) ? 2000 : 1900;

        int mese = decodificaMese(meseChar);

        int giorno = Integer.parseInt(giornoStr);
        if (giorno > 40) {
            giorno -= 40;
        }

        LocalDate dataNascita = LocalDate.of(anno, mese, giorno);
        int eta = Period.between(dataNascita, LocalDate.now()).getYears();

        return new PersonaInfo(dataNascita, eta);
    }

    private int decodificaMese(char codiceMese) {
        return switch (codiceMese) {
            case 'A' -> 1;  case 'B' -> 2;  case 'C' -> 3;
            case 'D' -> 4;  case 'E' -> 5;  case 'H' -> 6;
            case 'L' -> 7;  case 'M' -> 8;  case 'P' -> 9;
            case 'R' -> 10; case 'S' -> 11; case 'T' -> 12;
            default -> throw new IllegalArgumentException("Mese non valido");
        };
    }

    public record PersonaInfo(LocalDate dataNascita, int eta) {}
}
