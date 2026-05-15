package com.example.conbd.controller;

import com.example.conbd.model.response.HoraResponse;
import com.example.conbd.service.IHoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subjects")
public class HoraController {

    @Autowired
    private IHoraService horaService;

    @GetMapping("/byClassroom")
    public ResponseEntity<HoraResponse> getSubjectsByClassroom(@RequestParam("id") Integer classroomId) {

        HoraResponse response = horaService.obtenerMateriasPorSalon(classroomId);

        if (response.getMaterias() == null || response.getMaterias().isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }
}