package com.example.demo.services;

import com.example.demo.dto.EstadisticasUsuariosDTO;
import com.example.demo.dto.UsuarioAdminDTO;
import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class AdminService
{
    private final AdminRepository adminRepo;
    private final UsuarioRepository usuarioRepo;
    private final DeportistaRepository deportistaRepo;
    private final EntrenadorRepository entrenadorRepo;
    private final NutricionistaRepository nutricionistaRepo;

    @Transactional(readOnly = true)
    public List<Admin> encontrarTodosAdmins()
    {
        return adminRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Admin> encontrarAdminId(Long idUsuario)
    {
        return adminRepo.findById(idUsuario);
    }

    @Transactional
    public Admin guardarAdmin(Admin admin)
    {
        return adminRepo.save(admin);
    }

    @Transactional
    public void eliminarAdmin(Long idUsuario)
    {
        adminRepo.deleteById(idUsuario);
    }

    @Transactional // En caso de error, hace rollback (se devuelve al punto inicial) y borra todo lo que se hizo hasta el error.
    public void eliminarUsuario(Long idUsuario){

        usuarioRepo.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuarioRepo.deleteById(idUsuario);
    }

    @Transactional
    public void banearUsuario(Long idUsuario)
    {
        Usuario usuario = usuarioRepo.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!usuario.isEstado())
        {
            throw new RuntimeException("El usuario ya està baneado");
        }

        usuario.setEstado(false);
    }

    @Transactional
    public void desbanearUsuario(Long idUsuario)
    {
        Usuario usuario = usuarioRepo.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (usuario.isEstado())
        {
            throw new RuntimeException("El usuario no està baneado");
        }

        usuario.setEstado(true);
    }

    @Transactional(readOnly = true)
    public EstadisticasUsuariosDTO obtenerEstadisticasUsuarios() {

        Long deportistas = deportistaRepo.count();
        Long entrenadores = entrenadorRepo.count();
        Long nutricionistas = nutricionistaRepo.count();

        Long totalUsuarios = deportistas + entrenadores + nutricionistas;

        Long usuariosBaneados =
                deportistaRepo.countByEstado(false)
                        + entrenadorRepo.countByEstado(false)
                        + nutricionistaRepo.countByEstado(false);

        return new EstadisticasUsuariosDTO(
                totalUsuarios,
                usuariosBaneados,
                deportistas,
                entrenadores,
                nutricionistas
        );
    }


    public List<UsuarioAdminDTO> deportistasBan() {
        return deportistaRepo.findByEstado(false)
                .stream()
                .map(usuario -> new UsuarioAdminDTO(
                        usuario.getIdUsuario(),
                        usuario.getNombreUsuario(),
                        usuario.getApellidoUsuario(),
                        usuario.getCorreo(),
                        "Deportista"
                ))
                .toList();
    }

    public List<UsuarioAdminDTO> entrenadoresBan() {
        return entrenadorRepo.findByEstado(false)
                .stream()
                .map(usuario -> new UsuarioAdminDTO(
                        usuario.getIdUsuario(),
                        usuario.getNombreUsuario(),
                        usuario.getApellidoUsuario(),
                        usuario.getCorreo(),
                        "Entrenador"
                ))
                .toList();
    }

    public List<UsuarioAdminDTO> nutricionistasBan() {
        return nutricionistaRepo.findByEstado(false)
                .stream()
                .map(usuario -> new UsuarioAdminDTO(
                        usuario.getIdUsuario(),
                        usuario.getNombreUsuario(),
                        usuario.getApellidoUsuario(),
                        usuario.getCorreo(),
                        "Nutricionista"
                ))
                .toList();
    }


    public List<UsuarioAdminDTO> obtenerUsuariosActivos() {

        List<UsuarioAdminDTO> usuarios = new ArrayList<>();

        deportistaRepo.findByEstado(true).forEach(usuario ->
                usuarios.add(new UsuarioAdminDTO(
                        usuario.getIdUsuario(),
                        usuario.getNombreUsuario(),
                        usuario.getApellidoUsuario(),
                        usuario.getCorreo(),
                        "Deportista"
                ))
        );

        entrenadorRepo.findByEstado(true).forEach(usuario ->
                usuarios.add(new UsuarioAdminDTO(
                        usuario.getIdUsuario(),
                        usuario.getNombreUsuario(),
                        usuario.getApellidoUsuario(),
                        usuario.getCorreo(),
                        "Entrenador"
                ))
        );

        nutricionistaRepo.findByEstado(true).forEach(usuario ->
                usuarios.add(new UsuarioAdminDTO(
                        usuario.getIdUsuario(),
                        usuario.getNombreUsuario(),
                        usuario.getApellidoUsuario(),
                        usuario.getCorreo(),
                        "Nutricionista"
                ))
        );

        return usuarios;
    }

}
