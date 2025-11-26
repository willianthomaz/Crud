package com.willianthomaz.projetorest;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ClienteService {

    private final Map<Long, Cliente> clientes = new ConcurrentHashMap<>();
    private final AtomicLong sequencia = new AtomicLong(1);

    public Cliente criar(Cliente cliente) {
        Long id = sequencia.getAndIncrement();
        cliente.setId(id);
        clientes.put(id, cliente);
        return cliente;
    }

    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes.values());
    }

    public Cliente buscarPorId(Long id) {
        Cliente cliente = clientes.get(id);
        if (cliente == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado");
        }
        return cliente;
    }

    public Cliente atualizar(Long id, Cliente cliente) {
        if (!clientes.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado");
        }
        cliente.setId(id);
        clientes.put(id, cliente);
        return cliente;
    }

    public void deletar(Long id) {
        if (clientes.remove(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado");
        }
    }
}
