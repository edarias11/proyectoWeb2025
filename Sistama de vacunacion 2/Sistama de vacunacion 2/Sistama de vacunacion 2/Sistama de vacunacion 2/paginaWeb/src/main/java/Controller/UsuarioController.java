/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Modelo.Usuario; // LLAMA ALA OTRA CLASE JAVA
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
/**
 *
 * @author PC
 */
@Controller
public class UsuarioController {

    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro"; // archivo registro.html
    }

    @PostMapping("/principal")
    public String registrar(@ModelAttribute Usuario usuario, Model model) {
        model.addAttribute("mensaje", "Usuario registrado correctamente");
        return "principal"; // vuelve al formulario
    }
}