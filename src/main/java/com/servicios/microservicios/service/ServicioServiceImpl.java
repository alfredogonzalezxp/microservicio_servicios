package com.servicios.microservicios.service;

import com.servicios.microservicios.model.Servicio;
import com.servicios.microservicios.repository.ServicioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioServiceImpl implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public List<Servicio> getAllServicios() {
        return servicioRepository.findAll();
    }

    @Override
    public Optional<Servicio> getServicioById(Long servicioId) {
        if (servicioId == null) {
            return Optional.empty();
        }
        return servicioRepository.findById(servicioId);
    }

    @Override
    public Servicio createServicio(Servicio servicio) {
        if (servicio == null) {
            throw new IllegalArgumentException("El objeto Servicio no puede ser nulo");
        }
        return servicioRepository.save(servicio);
    }

    @Override
    public Optional<Servicio> updateServicio(Long servicioId, Servicio servicioDetails) {
        if (servicioId == null) {
            return Optional.empty();
        }
        return servicioRepository.findById(servicioId)
                .map(servicio -> {
                    servicio.setNombreServicio(servicioDetails.getNombreServicio());
                    servicio.setObservaciones(servicioDetails.getObservaciones());
                    return servicioRepository.save(servicio);
                });
    }

    @Override
    public boolean deleteServicio(Long servicioId) {
        if (servicioId == null) {
            return false;
        }
        if (servicioRepository.existsById(servicioId)) { // Now safe from NullPointerException
            servicioRepository.deleteById(servicioId);
            return true;
        }
        return false;
    }
}