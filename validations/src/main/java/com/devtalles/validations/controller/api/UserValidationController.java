package com.devtalles.validations.controller.api;

import com.devtalles.validations.model.User;
import com.devtalles.validations.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserValidationController {

    private final UserService userService;

    // @Valid ejecuta las reglas (como el FormRequest o $request->validate())
    // BindingResult solo guarda el resultado (como el $validator->errors() de Validator::make())
    @PostMapping({"/validate-and-save", "/validate-and-save/"})
    public ResponseEntity<String> validateAndSaveUser(@Valid @RequestBody User user, BindingResult bindingResult) {
if(bindingResult.hasErrors()){
    List<String> errors = bindingResult.getAllErrors()
            .stream()
            .map(objectError -> objectError.getDefaultMessage())
            .toList();
return ResponseEntity.badRequest().body("Errores de validación " + String.join(", ", errors));
}

userService.saveUser(user);
return ResponseEntity.ok("Usuario validado y guardado correctamente.");
}
}
