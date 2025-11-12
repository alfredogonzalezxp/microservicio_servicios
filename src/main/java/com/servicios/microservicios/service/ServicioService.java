package com.servicios.microservicios.service;

import com.servicios.microservicios.model.Servicio;
import java.util.List;
import java.util.Optional;

public interface ServicioService {
    List<Servicio> getAllServicios();
    Optional<Servicio> getServicioById(Long servicioId);
    Servicio createServicio(Servicio servicio);
    Optional<Servicio> updateServicio(Long servicioId, Servicio servicioDetails);
    boolean deleteServicio(Long servicioId);
}