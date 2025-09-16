import Usecases.CreateTaskUseCase;
import entities.Task;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repositories.InMemoryTaskRepository;

import static org.junit.jupiter.api.Assertions.*;

public class CreateTaskUseCaseTest {

    private InMemoryTaskRepository repository;
    private CreateTaskUseCase createTaskUseCase;

    @BeforeEach
    void setup() {
        repository = new InMemoryTaskRepository();
        createTaskUseCase = new CreateTaskUseCase(repository);
    }


    @Test
    void deveCriarTarefaComSucesso() {
        Task task = createTaskUseCase.execute("1", "Estudar Clean Architecture");

        assertNotNull(task);
        assertEquals("1",task.getId());
        assertEquals("Estudar Clean Architecture",task.getDescription());
        assertFalse(task.isCompleted());
    }
    @Test
    void naoDeveCriarTarefaComDescricaoVazia(){
        Exception exception = assertThrows(IllegalArgumentException.class,()->{
           createTaskUseCase.execute("2","");
        });

        assertEquals("Descrição da tarefa não pode ser vazia", exception.getMessage());
    }
}
