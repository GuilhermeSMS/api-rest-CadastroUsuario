package muniz.api_rest_CadastroUsuario.service;

import lombok.RequiredArgsConstructor;
import muniz.api_rest_CadastroUsuario.dto.UserDTO;
import muniz.api_rest_CadastroUsuario.model.UserModel;
import muniz.api_rest_CadastroUsuario.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserModel register(UserDTO dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }

        UserModel user = new UserModel();
        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());
        user.setSenha(dto.getSenha());

        return userRepository.save(user);
    }

    public List<UserModel> listAll() {
        return userRepository.findAll();
    }
}
