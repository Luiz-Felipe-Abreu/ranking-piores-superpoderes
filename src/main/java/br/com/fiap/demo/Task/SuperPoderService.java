package br.com.fiap.demo.Task;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuperPoderService {


    private final SuperPoderRepository taskRepository;

    public SuperPoderService(SuperPoderRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<NomeSuperpoder> getAllTasks(){
        List<NomeSuperpoder> tasks = taskRepository.findByOrderByNivelInutilidadeDesc();
        return tasks;
    }
}