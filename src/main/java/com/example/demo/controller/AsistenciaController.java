package com.example.demo.controller;

import com.example.demo.model.Asistencia;
import com.example.demo.repository.AsistenciaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciaController {

    private final AsistenciaRepository asistenciaRepository;

    public AsistenciaController(AsistenciaRepository asistenciaRepository) {
        this.asistenciaRepository = asistenciaRepository;
    }

    // Sincronización por lote: recibe lo acumulado en modo offline
    @PostMapping("/sync")
    public ResponseEntity<?> sincronizar(@RequestBody List<Asistencia> lote) {
        int guardadas = 0;
        int duplicadas = 0;
        int invalidas = 0;

        for (Asistencia a : lote) {
            boolean sinId = a.getId() == null || a.getId().isBlank();
            boolean sinCodigo = a.getCodigoAsistente() == null || a.getCodigoAsistente().isBlank();
            if (sinId || sinCodigo) {
                invalidas++;
            } else if (asistenciaRepository.existsById(a.getId())) {
                duplicadas++; // ya estaba: un reintento no la duplica
            } else {
                asistenciaRepository.save(a);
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

    // Lista las asistencias, con filtro opcional por evento: /api/asistencias?eventoId=1
    @GetMapping
    public List<Asistencia> listar(@RequestParam(required = false) Long eventoId) {
        if (eventoId != null) {
            return asistenciaRepository.findByEventoId(eventoId);
        }
        return asistenciaRepository.findAll();
    }
}