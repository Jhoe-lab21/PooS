package org.example.controlador;

import org.example.modelo.Persona;
import org.example.servicio.IPersonaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/personas")
public class PersonaControlador {

    @Autowired
    private IPersonaServicio servicio;

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("personas", servicio.listarPersonas());
        return "persona/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        Persona persona = new Persona();
        model.addAttribute("persona", persona);
        return "persona/create";
    }

    @PostMapping("/store")
    public String store(@ModelAttribute("persona") Persona persona) {
        servicio.agregarPersona(persona);
        return "redirect:/personas/index";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("persona", servicio.editarPersona(id));
        return "persona/edit";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("persona") Persona persona) {
        Persona p = new Persona();
        p.setId(id);
        p.setNombres(persona.getNombres());
        p.setApellidos(persona.getApellidos());
        p.setDni(persona.getDni());
        p.setMesNac(persona.getMesNac());
        p.setSigZod(persona.getSigZod());
        servicio.actualizarPersona(p);
        return "redirect:/personas/index";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        servicio.eliminarPersona(id);
        return "redirect:/personas/index";
    }

}