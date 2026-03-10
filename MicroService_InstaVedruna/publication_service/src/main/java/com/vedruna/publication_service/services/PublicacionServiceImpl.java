package com.vedruna.publication_service.services;

import java.util.List;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.vedruna.publication_service.dto.PublicacionDTO;
import com.vedruna.publication_service.mappers.PublicacionMapper;
import com.vedruna.publication_service.persistance.models.Publicacion;
import com.vedruna.publication_service.persistance.models.Privacidad;
import com.vedruna.publication_service.persistance.repositories.PublicacionRepository;

@Service
public class PublicacionServiceImpl implements PublicacionService {

    @Autowired
    private PublicacionRepository publicacionRepository;

    @Autowired
    private PublicacionMapper publicacionMapper;

    @Autowired
    private org.springframework.jdbc.core.JdbcTemplate jdbcTemplate;

    @jakarta.annotation.PostConstruct
    public void init() {
        try {
            System.out.println("--- DB FIX START ---");
            // Fix case
            jdbcTemplate.execute("UPDATE publicaciones SET privacidad = UPPER(privacidad) WHERE privacidad IS NOT NULL");
            // Fix nulls or empty or invalid (defaults to PUBLICO)
            jdbcTemplate.execute("UPDATE publicaciones SET privacidad = 'PUBLICO' WHERE privacidad IS NULL OR privacidad = '' OR privacidad NOT IN ('PUBLICO', 'SEGUIDORES', 'PRIVADO')");
            
            List<String> currentValues = jdbcTemplate.queryForList("SELECT DISTINCT privacidad FROM publicaciones", String.class);
            System.out.println("Current distinct privacidad values: " + currentValues);
            System.out.println("--- DB FIX END ---");
        } catch (Exception e) {
            System.err.println("DB Fix failed: " + e.getMessage());
        }
    }

    @Transactional
    @Override
    public PublicacionDTO crearPublicacion(PublicacionDTO publicacionDTO) {
        Publicacion publicacion = publicacionMapper.toEntity(publicacionDTO);
        publicacion = publicacionRepository.save(publicacion);
        return publicacionMapper.toDTO(publicacion);
    }

    @Transactional(readOnly = true)
    @Override
    public PublicacionDTO obtenerPublicacionPorId(Long id) {
        Publicacion publicacion = publicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Publicación no encontrada"));
        return publicacionMapper.toDTO(publicacion);
    }

    @Transactional(readOnly = true)
    @Override
    public List<PublicacionDTO> obtenerPublicacionesPorUsuario(String userId) {
        List<Publicacion> publicaciones = publicacionRepository.findByUserId(userId);
        return publicaciones.stream()
                .map(publicacionMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<PublicacionDTO> obtenerTodasLasPublicaciones(String userId) {
        List<Publicacion> publicas = publicacionRepository.findByPrivacidad(Privacidad.PUBLICO);
        // Simplificación: En un sistema real aquí se filtrarían las privadas del autor o seguidos.
        // Dado que no tenemos el SeguidorService aquí de forma directa (es otro micro), 
        // devolvemos las públicas y las del propio usuario si las hay.
        List<Publicacion> delUsuario = publicacionRepository.findByUserId(userId);
        
        List<PublicacionDTO> result = new ArrayList<>(publicas.stream().map(publicacionMapper::toDTO).toList());
        delUsuario.stream()
            .map(publicacionMapper::toDTO)
            .filter(dto -> dto.getPrivacidad() == Privacidad.PRIVADO)
            .forEach(result::add);

        result.sort((p1, p2) -> {
            if (p1.getCreatedAt() == null) return 1;
            if (p2.getCreatedAt() == null) return -1;
            return p2.getCreatedAt().compareTo(p1.getCreatedAt());
        });
        return result;
    }

    @Transactional(readOnly = true)
    @Override
    public List<PublicacionDTO> obtenerPublicacionesPorIds(List<Long> ids) {
        return publicacionRepository.findAllById(ids).stream()
                .map(publicacionMapper::toDTO)
                .toList();
    }
}
