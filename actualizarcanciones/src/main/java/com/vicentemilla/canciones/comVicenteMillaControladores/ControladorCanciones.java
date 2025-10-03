package com.vicentemilla.canciones.comVicenteMillaControladores;

import com.vicentemilla.canciones.comVicenteMillaModelos.Cancion;
import com.vicentemilla.canciones.comVicenteMillaServicios.ServicioCanciones;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;


@Controller
@RequestMapping("/canciones")
public class ControladorCanciones {

    @Autowired
    private ServicioCanciones servicioCanciones;

    @GetMapping
    public String listarCanciones(Model model) {
        List<Cancion> canciones = servicioCanciones.obtenerTodasLasCanciones();
        model.addAttribute("canciones", canciones);
        return "Canciones";
    }
    @GetMapping("/detalle/{id}")
    public String detalleCancion(@PathVariable Long id, Model model) {
        Cancion cancion = servicioCanciones.obtenerCancionPorId(id);
        model.addAttribute("cancion", cancion);
        return "detalleCanciones";
    }
    @GetMapping("/formulario/agregar")
    public String formularioAgregar(Model model) {
        model.addAttribute("cancion", new Cancion());
        return "agregarCancion";
    }
    @PostMapping("/procesa/agregar")
    public String agregarCancion(@Valid @ModelAttribute Cancion cancion, BindingResult validaciones) {
        if (validaciones.hasErrors()) {
            return "agregarCancion";
        }
        servicioCanciones.agregarCancion(cancion);
        return "redirect:/canciones";
    }
    @GetMapping("/formulario/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Cancion cancion = servicioCanciones.obtenerCancionPorId(id);
        model.addAttribute("cancion", cancion);
        return "editarCancion";
    }
    @PostMapping("/editar")
    public String editarCancion(@ModelAttribute Cancion cancion) {
        servicioCanciones.actualizaCancion(cancion);
        return "redirect:/canciones";
    }



    @PutMapping("/procesa/editar/{idCancion}")
    public String procesarEditarCancion(@PathVariable Long idCancion,
                                        @Valid @ModelAttribute Cancion cancion,
                                        BindingResult validaciones) {
        if (validaciones.hasErrors()) {
            return "editarCancion";
        }
        cancion.setId(idCancion);
        this.servicioCanciones.actualizaCancion(cancion);
        return "redirect:/canciones";
    }
    

}
