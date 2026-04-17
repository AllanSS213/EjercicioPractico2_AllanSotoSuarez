package com.caso2.controller;

import com.caso2.domain.Rol;
import com.caso2.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rol")
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("roles", rolService.getRoles());
        return "rol/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Rol rol) {
        return "rol/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(Rol rol) {
        rolService.save(rol);
        return "redirect:/rol/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Rol rol, Model model) {
        rol = rolService.getRol(rol.getId());
        model.addAttribute("rol", rol);
        return "rol/modifica";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Rol rol) {
        rolService.delete(rol);
        return "redirect:/rol/listado";
    }
}
