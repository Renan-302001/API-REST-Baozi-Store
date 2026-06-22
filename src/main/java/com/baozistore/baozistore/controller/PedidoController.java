package com.baozistore.baozistore.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozistore.baozistore.model.Pedido;
import com.baozistore.baozistore.repository.PedidoRepository;


@RestController
@RequestMapping("/pedidos")
public class PedidoController {

private final PedidoRepository pedidoRepository;
	
	public PedidoController(PedidoRepository pedidoRepository) {
		this.pedidoRepository = pedidoRepository;
	}

	@GetMapping
	public List<Pedido> listarTodos() {
		return pedidoRepository.findAll();
	}
	
	@PostMapping
	public Pedido criarPedido(@RequestBody Pedido pedido) {
		return pedidoRepository.save(pedido);
	}
	
	@GetMapping("/{id}")
	public Pedido buscaPorId(@PathVariable Long id) {
		return pedidoRepository.findById(id).orElse(null);
	}
	
	@DeleteMapping("/{id}")
	public void deletarPedido(@PathVariable Long id) {
		pedidoRepository.deleteById(id);
	}
}
