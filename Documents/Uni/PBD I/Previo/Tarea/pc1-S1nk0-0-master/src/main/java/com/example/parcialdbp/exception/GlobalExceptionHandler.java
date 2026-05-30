package com.example.parcialdbp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<Map<String, String>> handleUserExists(UserAlreadyExistException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("username o email ya registrado", ex.getMessage()));
    }

    @ExceptionHandler(InvalidEmailDomainException.class)
    public ResponseEntity<Map<String, String>> handleEmalExist(InvalidEmailDomainException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(" no termina con @utec.edu.pe", ex.getMessage()));
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Map<String, String>> handleInvalidCredentials(InvalidCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(" Credenciales incorrectas", ex.getMessage()));
    }

    @ExceptionHandler(AlreadyRegisteredException.class)
    public ResponseEntity<Map<String, String>> handleAlreadyRegistered(AlreadyRegisteredException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(" el usuario ya esta registrado", ex.getMessage()));
    }

    @ExceptionHandler(ClubNameAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleAlreadyExistsClub(ClubNameAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(" ya existe un club con ese nombre", ex.getMessage()));
    }

    @ExceptionHandler(ClubNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleClubNotFound(ClubNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("No se encontro un Club con ese nomrbe", ex.getMessage()));
    }

    @ExceptionHandler(EventFullException.class)
    public ResponseEntity<Map<String, String>> handleEventFull(EventFullException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("El evento ya esta lleno", ex.getMessage()));
    }

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEventNotFound(EventNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("El evento no existe", ex.getMessage()));
    }

    @ExceptionHandler(UnauthorizedClubActionException.class)
    public ResponseEntity<Map<String, String>> handleNotPresident(UnauthorizedClubActionException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("Solo el presidente tiene acceso", ex.getMessage()));
    }


}