package com.example.biblioteca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.model.User;
import com.example.biblioteca.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void checkAdmin(User user) throws Exception {
        if (user == null || !user.isAdmin()) {
            throw new Exception("Acesso negado: apenas administradores podem realizar esta ação");
        }
    }

    // Cadastrar usuário
    public User registerUser(User user) throws Exception {
        // verifica se já existe um usuario com o mesmo email
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new Exception("Email já cadastro");
        }
        return userRepository.save(user);
    }

    // Listar todos os usuários
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Buscar usuario por ID
    public User getUserById(int id) throws Exception {
        return userRepository.findById(id).orElseThrow(() -> new Exception("Usuario não encontrado"));
    }

    // Atualizar
    public User updateUser(int id, User userDetails) throws Exception {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new Exception("Usúario não encontrado" + id));

        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setPassword(userDetails.getPassword());
        user.setAdmin(userDetails.isAdmin());

        return userRepository.save(user);
    }

    // Deletar
    public void deleteUser(int id) throws Exception {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new Exception("Usúario não encontrado com id: " + id));
        userRepository.delete(user);
    }

    public User login(String email, String password) throws Exception {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new Exception("Usuário não encontrado");
        }
        if (!user.getPassword().equals(password)) {
            throw new Exception("Senha incorreta");
        }
        return user;
    }

}
