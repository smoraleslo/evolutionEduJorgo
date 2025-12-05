package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.UserFormResponseDto;
import com.evoedu.backend.entities.CategoriaDeMadurez;
import com.evoedu.backend.entities.Pregunta;
import com.evoedu.backend.entities.PuntajeDimension;
import com.evoedu.backend.entities.Reporte;
import com.evoedu.backend.entities.Respuesta;
import com.evoedu.backend.entities.RespuestaUsuario;
import com.evoedu.backend.entities.SeleccionUsuario;
import com.evoedu.backend.entities.Subdimension;
import com.evoedu.backend.repositories.ICategoriaDeMadurezRepository;
import com.evoedu.backend.repositories.IPreguntaRepository;
import com.evoedu.backend.repositories.IRespuestaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final IPreguntaRepository preguntaRepository;
    private final IRespuestaRepository respuestaRepository;
    private final ICategoriaDeMadurezRepository categoriaDeMadurezRepository;

    @Transactional
    public List<SeleccionUsuario> processSeleccionUsuario(UserFormResponseDto userFormResponseDto, RespuestaUsuario respuestaUsuario) {
        Map<Long, Pregunta> preguntas = userFormResponseDto.getRespuestas().keySet().stream()
            .collect(Collectors.toMap(id -> id, id -> preguntaRepository.findById(id).get()));
    
        Map<Long,Respuesta> respuestas = userFormResponseDto.getRespuestas().values().stream()
            .collect(Collectors.toMap(id -> id, id -> respuestaRepository.findById(id).get()));
        
        List<SeleccionUsuario> lSeleccionesUsuario = new ArrayList<>();
        
        for (Map.Entry<Long, Long> entry : userFormResponseDto.getRespuestas().entrySet()) {
            Long preguntaId = entry.getKey();
            Long respuestaId = entry.getValue();
    
            Pregunta pregunta = preguntas.get(preguntaId);
            Respuesta respuesta = respuestas.get(respuestaId);
    
            if (pregunta != null && respuesta != null) {
                Subdimension subdimension = pregunta.getSubdimension();
    
                // Crear y configurar el objeto SeleccionUsuarioDto
                SeleccionUsuario seleccion = new SeleccionUsuario();
                seleccion.setRespuesta(respuesta);
                seleccion.setSubdimension(subdimension);
                seleccion.setRespuesta_usuario(respuestaUsuario);
    
                // Añadir a la lista de selecciones procesadas
                lSeleccionesUsuario.add(seleccion);
            }
        }
        // Retornar la lista de selecciones procesadas
        return lSeleccionesUsuario;
    }

    @Transactional
    public List<PuntajeDimension> calcPuntajeDimension(List<SeleccionUsuario> selecciones_usuario,
            Reporte reporte) {
        List<PuntajeDimension> lPuntajeDimension = new ArrayList<>();
        for(PuntajeDimension puntajeDimension: reporte.getPuntajes_dimensiones()){
            Float puntaje = 0f;
            System.out.println(selecciones_usuario.size());
            for(SeleccionUsuario seleccionUsuario: selecciones_usuario){
                if(puntajeDimension.getDimension().equals(seleccionUsuario.getSubdimension().getDimension())){
                    puntaje+= seleccionUsuario.getRespuesta().getPuntaje() * 
                    seleccionUsuario.getSubdimension().getEnfoque_evaluacion().getPonderacion();
                }
            }
            if(reporte.getCantidad_respuestas()==0l){
                puntajeDimension.setPuntaje(puntaje);
            }else{ 
                puntajeDimension.setPuntaje((puntajeDimension.getPuntaje()+puntaje)/2);
            }
            puntajeDimension.setPorcentaje(puntajeDimension.getPuntaje()/puntajeDimension.getDimension().getPuntaje()*100 );
            lPuntajeDimension.add(puntajeDimension);
        }
        System.out.println("finsh calcPuntajeDimension");
        return lPuntajeDimension;
    }

    @Transactional
    public Reporte updateReporte(Reporte reporte,List<PuntajeDimension> lPuntajeDimension) {
        System.out.println("HERE");
        reporte.setPuntajes_dimensiones(lPuntajeDimension);
        reporte.setCantidad_respuestas(reporte.getCantidad_respuestas()+1);
        Float indiceNivelMadurez = 0f;
        for(PuntajeDimension puntajeDimension: lPuntajeDimension){
            indiceNivelMadurez += puntajeDimension.getPuntaje();
        }
        reporte.setIndicador_nivel_madurez(indiceNivelMadurez/reporte.getCantidad_respuestas());
        for(Long id : new Long[]{1L, 2L, 3L, 4L, 5L}) {  
            CategoriaDeMadurez categoriaDeMadurez = categoriaDeMadurezRepository.findById(id).get();      
            if(reporte.getIndicador_nivel_madurez() >= categoriaDeMadurez.getRango_inferior() && 
            reporte.getIndicador_nivel_madurez() <= categoriaDeMadurez.getRango_superior()){
                reporte.setCategoria_madurez(categoriaDeMadurez);
                break;
            }
        }
        return reporte;
    }

}
