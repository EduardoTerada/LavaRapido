package SENAI.ipiranga.com.lavaRapido.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.ipiranga.com.lavaRapido.Model.Veiculos;

@Repository

public interface VeiculosRepository extends JpaRepository<Veiculos, Long>{
	    public List<Veiculos> findByIdVeiculosContainingIgnoreCase(Long IdVeiculo);
		public List<Veiculos> findByusuariosContainingIgnoreCase(String usuarios);
		public List<Veiculos> findBymodeloContainingIgnoreCase(String modelo);
		public List<Veiculos> findByplacaContainingIgnoreCase(String placa);

}