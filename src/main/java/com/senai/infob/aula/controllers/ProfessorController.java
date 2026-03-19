package com.senai.infob.aula.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.senai.infob.aula.models.Professor;
import com.senai.infob.aula.services.ProfessorService;






@RestController
public class ProfessorController {

    @Autowired
    public ProfessorService professorService;
    
    @GetMapping("/count")
    public Long count() {
        return professorService.count();
    }
    
    @PostMapping("/salvar")
    public Professor salvar(@RequestBody Professor professor) {
        return professorService.salvar(professor);
    }

    @DeleteMapping("/deletar/{id}")
    public String deletar(@PathVariable Integer id){
        boolean deletou = professorService.delete(id);
        if (deletou) {
            return "Usuario removido com sucesso";
        }
        return "falha ao remover o usuario";
    }

    @GetMapping("/buscar/{id}")
        public Professor buscar(@PathVariable Integer id) {
        return professorService.buscar(id);
    }
    
    @GetMapping("/listar")
    public List<Professor> listar() {
        return professorService.listar();
    }

    @PutMapping("atualizar/{id}")
    public Professor atualizar(@PathVariable Integer id, @RequestBody Professor professor) {
        return professorService.atualizar(id, professor);
    }
}
