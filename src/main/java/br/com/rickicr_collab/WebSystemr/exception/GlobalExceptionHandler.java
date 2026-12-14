package br.com.rickicr_collab.WebSystemR.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import br.com.rickicr_collab.WebSystemR.dto.error.ErroResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Tratamento para exceção de usuário não encontrado
    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<ErroResponseDTO> tratarUsuarioNaoEncontrado(UsuarioNaoEncontradoException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(criarErroResponse(HttpStatus.NOT_FOUND, ex.getMessage()));
    }

    // Tratamento para exceção de email já cadastrado
    @ExceptionHandler(EmailJaCadastradoException.class)
    public ResponseEntity<ErroResponseDTO> tratarEmailJaCadastrado(EmailJaCadastradoException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(criarErroResponse(HttpStatus.CONFLICT, ex.getMessage()));

    }

    // Tratamento para exceção de login já cadastrado
    @ExceptionHandler(LoginJaCadastradoException.class)
    public ResponseEntity<ErroResponseDTO> tratarLoginJaCadastrado(LoginJaCadastradoException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(criarErroResponse(HttpStatus.CONFLICT, ex.getMessage()));
    }

    // Tratamento para exceção de validação de campos
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarValidacaoCampos(MethodArgumentNotValidException ex){
        Map<String, String> erros = new HashMap<String, String>();
        ex.getBindingResult()
        .getFieldErrors()
        .forEach(error -> erros.putIfAbsent(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }

    // Tratamento para exceção de CPF já cadastrado
    @ExceptionHandler(CpfJaCadastradoException.class)
    public ResponseEntity<ErroResponseDTO> tratarCpfJaCadastrado(CpfJaCadastradoException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(criarErroResponse(HttpStatus.CONFLICT, ex.getMessage()));
    }

    // Tratamento para exceção de cliente não encontrado
    @ExceptionHandler(ClienteNaoEncontradoException.class)
    public ResponseEntity<ErroResponseDTO> tratarClienteNaoEncontrado(ClienteNaoEncontradoException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(criarErroResponse(HttpStatus.NOT_FOUND, ex.getMessage()));
    }


    private ErroResponseDTO criarErroResponse(HttpStatus status, String message){
        return new ErroResponseDTO(
            LocalDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            message
        );
    }
}
