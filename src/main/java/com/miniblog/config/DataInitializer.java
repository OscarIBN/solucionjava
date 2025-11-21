package com.miniblog.config;

import com.miniblog.entity.*;
import com.miniblog.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private UsuarioRolRepository usuarioRolRepository;

    @Autowired
    private PublicacionRepository publicacionRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Verificar si ya existen datos
        if (rolRepository.count() > 0) {
            System.out.println("Los datos de ejemplo ya existen. Saltando inicialización.");
            return;
        }

        System.out.println("Inicializando datos de ejemplo...");

        // Crear Roles
        Rol rolAdmin = new Rol();
        rolAdmin.setTipo("Administrador");
        rolAdmin = rolRepository.save(rolAdmin);
        System.out.println("✓ Rol 'Administrador' creado");

        Rol rolUsuario = new Rol();
        rolUsuario.setTipo("Usuario");
        rolUsuario = rolRepository.save(rolUsuario);
        System.out.println("✓ Rol 'Usuario' creado");

        Rol rolModerador = new Rol();
        rolModerador.setTipo("Moderador");
        rolModerador = rolRepository.save(rolModerador);
        System.out.println("✓ Rol 'Moderador' creado");

        // Crear Usuarios
        Usuario usuario1 = new Usuario();
        usuario1.setUsuario("admin");
        usuario1.setContraseña("admin123");
        usuario1.setEstado("Activo");
        usuario1 = usuarioRepository.save(usuario1);
        System.out.println("✓ Usuario 'admin' creado");

        Usuario usuario2 = new Usuario();
        usuario2.setUsuario("usuario1");
        usuario2.setContraseña("user123");
        usuario2.setEstado("Activo");
        usuario2 = usuarioRepository.save(usuario2);
        System.out.println("✓ Usuario 'usuario1' creado");

        Usuario usuario3 = new Usuario();
        usuario3.setUsuario("maria");
        usuario3.setContraseña("maria123");
        usuario3.setEstado("Activo");
        usuario3 = usuarioRepository.save(usuario3);
        System.out.println("✓ Usuario 'maria' creado");

        // Crear Personas
        Persona persona1 = new Persona();
        persona1.setNombres("Juan");
        persona1.setApellidos("Pérez");
        persona1.setSexo("Masculino");
        persona1.setPais("México");
        persona1.setDireccion("Calle Principal 123");
        persona1.setUsuario(usuario1);
        persona1 = personaRepository.save(persona1);
        System.out.println("✓ Persona 'Juan Pérez' creada");

        Persona persona2 = new Persona();
        persona2.setNombres("María");
        persona2.setApellidos("González");
        persona2.setSexo("Femenino");
        persona2.setPais("España");
        persona2.setDireccion("Avenida Central 456");
        persona2.setUsuario(usuario2);
        persona2 = personaRepository.save(persona2);
        System.out.println("✓ Persona 'María González' creada");

        Persona persona3 = new Persona();
        persona3.setNombres("Carlos");
        persona3.setApellidos("Rodríguez");
        persona3.setSexo("Masculino");
        persona3.setPais("Colombia");
        persona3.setDireccion("Carrera 7 # 45-67");
        persona3.setUsuario(usuario3);
        persona3 = personaRepository.save(persona3);
        System.out.println("✓ Persona 'Carlos Rodríguez' creada");

        // Asignar Roles a Usuarios
        UsuarioRol usuarioRol1 = new UsuarioRol();
        usuarioRol1.setUsuario(usuario1);
        usuarioRol1.setRol(rolAdmin);
        usuarioRolRepository.save(usuarioRol1);
        System.out.println("✓ Rol 'Administrador' asignado a 'admin'");

        UsuarioRol usuarioRol2 = new UsuarioRol();
        usuarioRol2.setUsuario(usuario2);
        usuarioRol2.setRol(rolUsuario);
        usuarioRolRepository.save(usuarioRol2);
        System.out.println("✓ Rol 'Usuario' asignado a 'usuario1'");

        UsuarioRol usuarioRol3 = new UsuarioRol();
        usuarioRol3.setUsuario(usuario3);
        usuarioRol3.setRol(rolModerador);
        usuarioRolRepository.save(usuarioRol3);
        System.out.println("✓ Rol 'Moderador' asignado a 'maria'");

        // Crear Publicaciones
        Publicacion publicacion1 = new Publicacion();
        publicacion1.setPersona(persona1);
        publicacion1.setCuerpo("¡Bienvenidos al miniblog! Esta es mi primera publicación. Espero que disfruten del contenido.");
        publicacionRepository.save(publicacion1);
        System.out.println("✓ Publicación 1 creada");

        Publicacion publicacion2 = new Publicacion();
        publicacion2.setPersona(persona1);
        publicacion2.setCuerpo("Hoy quiero compartir con ustedes algunas reflexiones sobre el desarrollo de software y las mejores prácticas.");
        publicacionRepository.save(publicacion2);
        System.out.println("✓ Publicación 2 creada");

        Publicacion publicacion3 = new Publicacion();
        publicacion3.setPersona(persona2);
        publicacion3.setCuerpo("¡Hola a todos! Me encanta formar parte de esta comunidad. Estoy aprendiendo mucho sobre programación.");
        publicacionRepository.save(publicacion3);
        System.out.println("✓ Publicación 3 creada");

        Publicacion publicacion4 = new Publicacion();
        publicacion4.setPersona(persona3);
        publicacion4.setCuerpo("Compartiendo mi experiencia con Spring Boot. Es un framework increíble para desarrollar aplicaciones REST.");
        publicacionRepository.save(publicacion4);
        System.out.println("✓ Publicación 4 creada");

        System.out.println("\n✅ Inicialización de datos completada exitosamente!");
        System.out.println("   - 3 Roles creados");
        System.out.println("   - 3 Usuarios creados");
        System.out.println("   - 3 Personas creadas");
        System.out.println("   - 3 Asignaciones de roles");
        System.out.println("   - 4 Publicaciones creadas");
    }
}

