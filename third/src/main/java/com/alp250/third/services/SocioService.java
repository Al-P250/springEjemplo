package com.alp250.third.services;

import com.alp250.third.models.SocioModel;
import com.alp250.third.repositories.SocioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SocioService {
    private final SocioRepository socioRepository;

    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    public Optional<SocioModel> obtener(String id){
        return socioRepository.findById(id);
    }

    public List<SocioModel> listar(){
        List<SocioModel> socios=socioRepository.findAll();

        if (socios.isEmpty()){
            System.out.println("DEBUG: SocioDDBB vacía, no preocuparse");
        }

        return socios;
    }
}
