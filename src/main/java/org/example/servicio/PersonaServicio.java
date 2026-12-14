package org.example.servicio;

import org.example.modelo.Persona;
import org.example.repositorio.PersonaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PersonaServicio implements IPersonaServicio {

    @Autowired
    private PersonaRepositorio repositorio;

    @Override
    public List<Persona> listarPersonas() {
        return (List<Persona>) repositorio.findAll();
    }

    @Override
    public Persona agregarPersona(Persona persona) {
        persona.setSigZod(obtenerSigno(persona.getMesNac()));
        return repositorio.save(persona);
    }

    @Override
    public Persona editarPersona(Long id) {
        return repositorio.findById(id).get();
    }

    @Override
    public Persona actualizarPersona(Persona persona) {
        persona.setSigZod(obtenerSigno(persona.getMesNac()));
        return repositorio.save(persona);
    }

    @Override
    public void eliminarPersona(Long id) {
        repositorio.deleteById(id);
    }

    private String obtenerSigno(String mes) {
        if (mes == null) {
            return "Desconocido";
        }
        switch (mes.toLowerCase()) {
            case "enero":
                return "capricornio";
            case "febrero":
                return "acuario";
            case "marzo":
                return "piscis";
            case "abril":
                return "aries";
            case "mayo":
                return "tauro";
            case "junio":
                return "géminis";
            case "julio":
                return "cáncer";
            case "agosto":
                return "leo";
            case "setiembre":
                return "virgo";
            case "octubre":
                return "libra";
            case "noviembre":
                return "escorpio";
            case "diciembre":
                return "sagitario";
            default:
                return "Desconocido";
        }
    }

}