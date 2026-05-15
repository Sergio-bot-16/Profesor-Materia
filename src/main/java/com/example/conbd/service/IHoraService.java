package com.example.conbd.service;

import com.example.conbd.model.response.HoraResponse;

public interface IHoraService {

    HoraResponse obtenerMateriasPorSalon(Integer classroomId);
}