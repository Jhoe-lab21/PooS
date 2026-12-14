package org.example.servicio;

import org.example.modelo.Persona;
import java.util.List;

public interface IPersonaServicio {

    public List<Persona> listarPersonas();

    public Persona agregarPersona(Persona persona);

    public Persona editarPersona(Long id);

    public Persona actualizarPersona(Persona persona);

    public void eliminarPersona(Long id);

}