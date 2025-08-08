package br.com.fiap.demo.Task;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SuperPoderRepository extends JpaRepository<NomeSuperpoder, Long> {
    List<NomeSuperpoder> findByOrderByNivelInutilidadeDesc();
}