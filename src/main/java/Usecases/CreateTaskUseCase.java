package Usecases;

import entities.Task;
import repositories.TaskRepository;

public class CreateTaskUseCase {
    private TaskRepository taskRepository;

    public CreateTaskUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public Task execute(String id,String description){
        if(description == null || description.isBlank()){
            throw new IllegalArgumentException("Descrição da tarefa não pode ser vazia");
        }
        Task task =  new Task(id, description);
        taskRepository.save(task);
        return task;
    }
}
