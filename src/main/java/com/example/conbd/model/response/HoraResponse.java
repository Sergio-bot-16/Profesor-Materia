package com.example.conbd.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor // Importante para la serialización de JSON
public class HoraResponse {
    private Integer id;
    private String name;
    private Integer hours;
    private String roomNumber;
    private List<MateriaResponse> materias;
}