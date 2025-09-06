package com.tuorg.cursos.controlador;

import com.tuorg.cursos.modelo.*;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api")
public class CursoController {

    public static HashMap<Integer, Curso> mapCurso = new HashMap<Integer, Curso>();

    @GetMapping("/curso/{id_curso}")
    public Curso consular(@PathVariable ("id_curso") int id_curso){
        Curso curso = mapCurso.get(id_curso);
        return curso;
    }

    @PostMapping("/registro")
    public Curso registrar(@RequestBody Curso nuevo){
        mapCurso.put(nuevo.getId_curso(), nuevo);
        return nuevo;
    }



}
