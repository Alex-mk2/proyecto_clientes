package com.proyecto.clientes;
import com.proyecto.clientes.repository.usuarioRepository;
import com.proyecto.clientes.service.usuarioService;
import com.proyecto.clientes.entity.usuarioEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.Mockito.when;

class UsuarioTest{

    @InjectMocks
    private usuarioService usuarioService;

    @Mock
    private usuarioRepository usuarioRepository;

    @BeforeEach()
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testFindByIdUsuario(){
        usuarioEntity usuario = new usuarioEntity();
        usuario.setId_usuario(1L);
        usuario.setUsername("testuser");
        usuario.setPassword("password");
        usuario.setRole("USER");
        usuario.setEmail("alexmellado@gmail.com");
        usuario.setTickets(null);
        usuarioRepository.save(usuario);
        when (usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        usuarioEntity foundUsuario = usuarioService.findByIdUsuario(1L);
        assert foundUsuario != null;
        assert foundUsuario.getUsername().equals("testuser");
        assert foundUsuario.getEmail().equals("alexmellado@gmail.com");
    }

    @Test
    public void testSaveUsuario(){
        usuarioEntity usuario = new usuarioEntity();
        usuario.setId_usuario(2L);
        usuario.setUsername("newuser");
        usuario.setPassword("newpassword");
        usuario.setRole("ADMIN");
        usuario.setEmail("alex@gmail.com");
        usuario.setTickets(null);
        when(usuarioRepository.save(usuario)).thenReturn(usuario);
        usuarioEntity savedUsuario = usuarioService.saveUsuario(usuario);
        assert savedUsuario != null;
        assert savedUsuario.getUsername().equals("newuser");
        assert savedUsuario.getEmail().equals("alex@gmail.com");
        assert savedUsuario.getRole().equals("ADMIN");
    }

    @Test
    public void testDeleteUsuario() {
        usuarioEntity usuario = new usuarioEntity();
        usuario.setId_usuario(3L);
        usuario.setUsername("deleteuser");
        usuario.setPassword("deletepassword");
        usuario.setRole("USER");
        usuario.setEmail("alex@gmail.com");
        usuario.setTickets(null);
        usuarioRepository.save(usuario);
        usuarioService.deleteUsuario(3L);
        when(usuarioRepository.findById(3L)).thenReturn(Optional.empty());
        usuarioEntity deletedUsuario = usuarioService.findByIdUsuario(3L);
        assert deletedUsuario == null;
    }

    @Test
    public void testUpdateUsuario() {
        usuarioEntity usuario = new usuarioEntity();
        usuario.setId_usuario(4L);
        usuario.setUsername("updateuser");
        usuario.setPassword("updatepassword");
        usuario.setRole("USER");
        usuario.setEmail("alex.gmail.com");
        usuario.setTickets(null);
        usuarioRepository.save(usuario);
        usuarioEntity usuarioDetails = new usuarioEntity();
        usuarioDetails.setUsername("updateduser");
        usuarioDetails.setPassword("updatedpassword");
        usuarioDetails.setRole("ADMIN");
        usuarioDetails.setEmail("alex.r@gmail.com");
        when(usuarioRepository.findById(4L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(usuario)).thenReturn(usuario);
        usuarioEntity updatedUsuario = usuarioService.updateUsuario(4L, usuarioDetails);
        assert updatedUsuario != null;
        assert updatedUsuario.getUsername().equals("updateduser");
        assert updatedUsuario.getPassword().equals("updatedpassword");
        assert updatedUsuario.getEmail().equals("alex.r@gmail.com");
        assert updatedUsuario.getRole().equals("ADMIN");
    }
}
