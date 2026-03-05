package com.alp250.third.repositories;

import com.alp250.third.models.SocioModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(collectionResourceRel = "socios", path = "socios")
public interface SocioRepository extends MongoRepository<SocioModel, String> {
    List<SocioModel> findByNombre(@Param("nombre") String nombre);
    SocioModel findByDni(@Param("dni") String dni);
}
