package SENAI.ipiranga.com.lavaRapido.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.stereotype.Repository;

import SENAI.ipiranga.com.lavaRapido.Model.Servicos;

public interface ServicosRepository extends JpaRepository<Servicos, Long>{
	
	public List<Servicos> findBydescricaoContainingIgnoreCase(String descricao);
	public List<Servicos> findByIdServicosContainingIgnoreCase(String IdServicos);


	

}
