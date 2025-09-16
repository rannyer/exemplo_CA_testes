package repositories;

import entities.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryTaskRepository implements TaskRepository{
    private Map<String, Task> storage = new HashMap<>();

    @Override
    public void save(Task task) {
        storage.put(task.getId(), task);
    }

    @Override
    public Task findById(String id) {
        return storage.get(id);
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(storage.values());
    }
}
