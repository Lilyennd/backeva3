package com.example.demo.controller;

import com.example.demo.model.Encuesta;
import com.example.demo.repository.EncuestaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/encuestas")
public class EncuestaController {

    private final EncuestaRepository encuestaRepository;

    public EncuestaController(EncuestaRepository encuestaRepository) {
        this.encuestaRepository = encuestaRepository;
    }


    @PostMapping("/sync")
    public ResponseEntity<?> sincronizar(@RequestBody List<Encuesta> lote) {
        int guardadas = 0;
        int duplicadas = 0;
        int invalidas = 0;

        for (Encuesta e : lote) {
            boolean sinId = e.getId() == null || e.getId().isBlank();
            boolean sinCorreo = e.getCorreoUsuario() == null || e.getCorreoUsuario().isBlank();
            if (sinId || sinCorreo) {
                invalidas++;
            } else if (encuestaRepository.existsById(e.getId())) {
                duplicadas++; // ya estaba: un reintento no la duplica
            } else {
                encuestaRepository.save(e);
                guardadas++;
            }
        }


        return ResponseEntity.ok(Map.of(
                "recibidas", lote.size(),
                "guardadas", guardadas,
                "duplicadas", duplicadas,
                "invalidas", invalidas
        ));
    }

    @GetMapping
    public List<Encuesta> listar(@RequestParam(required = false) Long eventoId) {
        if (eventoId != null) {
            return encuestaRepository.findByEventoId(eventoId);
        }
        return encuestaRepository.findAll();
    }
}