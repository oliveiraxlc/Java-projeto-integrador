package com.senai.infob.aula.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.infob.aula.models.Estudante;
import com.senai.infob.aula.repositories.EstudanteRepository;

@Service
public class EstudanteService {
    
    @Autowired
    public EstudanteRepository estudanteRepository;

    public Long count(){
        return estudanteRepository.count();
    } 
    public Estudante salvar(Estudante estudante) {
        return estudanteRepository.save(estudante);
    }
    
    public boolean  delete(Integer id) {
        Estudante estudante = estudanteRepository.findById(id).get();
        if(estudante != null) {
            estudanteRepository.deleteById(id);
            return true;
        }
    return false;
    }

    public Estudante buscar (Integer id){
        return estudanteRepository.findById(id).get();
    }    

    public List<Estudante> listar() {
        return estudanteRepository.findAll();
    }

    public Estudante atualizar (Integer id, Estudante estudanteAtualizado){
        Estudante e = buscar(id);
        if (e != null){
            estudanteAtualizado.setId(id);
            return estudanteRepository.save(estudanteAtualizado);
    } 
    return null;
}
}