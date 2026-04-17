package com.caso2.controller;

import com.caso2.domain.Evento;
import com.caso2.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/evento")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("eventos", eventoService.getEventos());
        return "evento/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Evento evento) {
        return "evento/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(Evento evento) {
        eventoService.save(evento);
        return "redirect:/evento/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Evento evento, Model model) {
        evento = eventoService.getEvento(evento.getId());
        model.addAttribute("evento", evento);
        return "evento/modifica";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Evento evento) {
        eventoService.delete(evento);
        return "redirect:/evento/listado";
    }
    
    
    @GetMapping("/consultas")
    public String consultas(Model model) {
        model.addAttribute("eventos", eventoService.getEventos());
        model.addAttribute("totalActivos", eventoService.contarActivos());
        return "evento/consultas";
    }
    
    @PostMapping("/buscar")
    public String buscar(@RequestParam("nombre") String nombre, Model model) {
        List<Evento> eventos = eventoService.buscarPorNombre(nombre);
        model.addAttribute("eventos", eventos);
        model.addAttribute("totalActivos", eventoService.contarActivos());
        model.addAttribute("searchTerm", nombre);
        return "evento/consultas";
    }
}
