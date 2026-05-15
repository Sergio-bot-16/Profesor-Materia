package com.example.conbd.service.imp;

import com.example.conbd.entity.Subject;
import com.example.conbd.model.response.HoraResponse;
import com.example.conbd.model.response.MateriaResponse;
import com.example.conbd.repository.IHoraRepository;
import com.example.conbd.service.IHoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HoraServiceImp implements IHoraService {

    @Autowired
    private IHoraRepository horaRepository;

    @Override
    public HoraResponse obtenerMateriasPorSalon(Integer classroomId) {

        HoraResponse response = new HoraResponse();

        List<Subject> materiasBD = horaRepository.findByClassroom_Id(classroomId);

        List<MateriaResponse> materias = new ArrayList<>();

        for (Subject s : materiasBD) {

            MateriaResponse m = new MateriaResponse();
            m.setNombreMateria(s.getName());
            m.setHoras(s.getHours());

            materias.add(m);
        }

        if (!materiasBD.isEmpty()) {
            response.setRoomNumber(
                    materiasBD.get(0).getClassroom().getRoom_number()
            );
        }

        response.setMaterias(materias);

        return response;
    }
}