package br.com.rickicr_collab.WebSystemR.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.rickicr_collab.WebSystemR.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByIdAndUsuarioId(long clienteID, long usuarioID);

    Optional<Cliente> findByIdAndUsuarioId(long clienteID, long usuarioID);

    List<Cliente> findAllByUsuarioId(long usuarioID);

    boolean existsByCpfAndUsuarioId(String cpf, Long usuarioID);

}
