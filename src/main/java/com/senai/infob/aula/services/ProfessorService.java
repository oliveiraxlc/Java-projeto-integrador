package com.senai.infob.aula.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.infob.aula.models.Professor;
import com.senai.infob.aula.repositories.ProfessorRepository;

@Service
public class ProfessorService {
    
    @Autowired
    public ProfessorRepository professorRepository;

    public Long count(){
        return professorRepository.count();
    } 
    public Professor salvar(Professor professor) {
        return professorRepository.save(professor);
    }
    
    public boolean  delete(Integer id) {
        Professor professor = professorRepository.findById(id).get();
        if(professor != null) {
            professorRepository.deleteById(id);
            return true;
        }
    return false;
    }

    public Professor buscar (Integer id){
        return professorRepository.findById(id).get();
    }    

    public List<Professor> listar() {
        return professorRepository.findAll();
    }

    public Professor atualizar (Integer id, Professor professorAtualizado){
        Professor e = buscar(id);
        if (e != null){
            professorAtualizado.setId(id);
            return professorRepository.save(professorAtualizado);
    } 
    return null;
}
}