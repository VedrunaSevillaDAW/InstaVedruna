package com.vedruna.like_service.clients;

import com.vedruna.like_service.dto.PublicacionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "publication-service", url = "http://localhost:8086")
public interface PublicationClient {
    @PostMapping("/api/publicaciones/batch")
    List<PublicacionDTO> obtenerPublicacionesPorIds(@RequestBody List<Long> ids);
}
