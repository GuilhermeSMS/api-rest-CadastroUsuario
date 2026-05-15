package muniz.api_rest_CadastroUsuario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import muniz.api_rest_CadastroUsuario.dto.UserDTO;
import muniz.api_rest_CadastroUsuario.model.UserModel;
import muniz.api_rest_CadastroUsuario.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User registration endpoints")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    @Operation(summary = "Register user")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "User registered successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid data")
    })
    public ResponseEntity<UserModel> register(@Valid @RequestBody UserDTO dto) {
        UserModel user = userService.register(dto);
        return ResponseEntity.status(201).body(user);
    }

    @GetMapping
    @Operation(summary = "List all users")
    public ResponseEntity<List<UserModel>> listAll() {
        return ResponseEntity.ok(userService.listAll());
    }
}
