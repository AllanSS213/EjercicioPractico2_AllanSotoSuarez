package com.caso2.controller;

import com.caso2.domain.Usuario;
import com.caso2.service.RolService;
import com.caso2.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private RolService rolService;

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("usuarios", usuarioService.getUsuarios());
        return "usuario/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Usuario usuario, Model model) {
        model.addAttribute("roles", rolService.getRoles());
        return "usuario/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(Usuario usuario) {
        usuarioService.save(usuario);
        return "redirect:/usuario/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Usuario usuario, Model model) {
        usuario = usuarioService.getUsuario(usuario.getId());
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolService.getRoles());
        return "usuario/modifica";
    }
    
    @GetMapping("/detalle/{id}")
    public String detalle(Usuario usuario, Model model) {
        usuario = usuarioService.getUsuario(usuario.getId());
        model.addAttribute("usuario", usuario);
        return "usuario/detalle";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Usuario usuario) {
        usuarioService.delete(usuario);
        return "redirect:/usuario/listado";
    }
}
