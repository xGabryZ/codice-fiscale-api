package com.example.codice_fiscale_api.controller;

import com.example.codice_fiscale_api.service.CodiceFiscaleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/codice-fiscale")
public class CodiceFiscaleController {

    private final CodiceFiscaleService codiceFiscaleService;

    public CodiceFiscaleController(CodiceFiscaleService codiceFiscaleService) {
        this.codiceFiscaleService = codiceFiscaleService;
    }

    @GetMapping
    public CodiceFiscaleService.PersonaInfo getDati(@RequestParam String cf) {
        return codiceFiscaleService.calcolaDati(cf);
    }
}
