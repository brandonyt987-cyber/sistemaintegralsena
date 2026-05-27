package com.sena.sistemaintegralsena.controller;

import com.sena.sistemaintegralsena.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/usuarios")
public class AdminUsuarioController {

        private final UsuarioService usuarioService;

        public AdminUsuarioController(UsuarioService usuarioService) {
                this.usuarioService = usuarioService;
        }

        @GetMapping("/aprobar/{id}")
        public String aprobar(@PathVariable Long id) {
                try {
                usuarioService.aprobarUsuario(id);
                } catch (Exception e) {
                // Puedes agregar un mensaje de error
                return "redirect:/usuarios?error=" + e.getMessage();
                }
                return "redirect:/usuarios";
        }

        @GetMapping("/rechazar/{id}")
        public String rechazar(@PathVariable Long id) {
                try {
                usuarioService.rechazarUsuario(id);
                } catch (Exception e) {
                // Puedes agregar un mensaje de error
                return "redirect:/usuarios?error=" + e.getMessage();
                }
                return "redirect:/usuarios";
        }
        }
