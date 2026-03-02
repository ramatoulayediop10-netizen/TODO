package com.ufc.todo.service;

import com.ufc.todo.entity.Task;
import com.ufc.todo.enums.Status;
import com.ufc.todo.repository.TaskRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    // Cette classe contient la logique metier.
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(Task task) {
        // Une nouvelle tache est EN_COURS.
        task.setStatus(Status.EN_COURS);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        // Liste du plus recent au plus ancien.
        return taskRepository.findAllByOrderByIdDesc();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tache non trouvee"));
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {
        Task task = getTaskById(id);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public Task markAsDone(Long id) {
        Task task = getTaskById(id);
        task.setStatus(Status.TERMINE);
        try {
            return taskRepository.save(task);
        } catch (DataIntegrityViolationException ex) {
            // Compatibilite avec les anciennes valeurs de la base.
            task.setStatus(Status.TERMINEE);
            return taskRepository.save(task);
        }
    }
}
