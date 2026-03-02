package com.ufc.todo.controller;

import com.ufc.todo.entity.Task;
import com.ufc.todo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskViewController {

    // Cette classe gere les actions de la page.
    private final TaskService taskService;

    public TaskViewController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Afficher toutes les taches.
    @GetMapping("/tasks")
    public String showTasks(Model model) {
        // Envoyer la liste a la page "task".
        model.addAttribute("tasks", taskService.getAllTasks());
        return "task";
    }

    // Ouvrir le formulaire d'ajout.
    @GetMapping("/tasks/new")
    public String newTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "task-new";
    }

    // Enregistrer une nouvelle tache.
    @PostMapping("/tasks/save")
    public String saveTask(Task task) {
        taskService.createTask(task);
        // Revenir a la liste.
        return "redirect:/tasks";
    }

    // Ouvrir le formulaire de modification.
    @GetMapping("/tasks/edit/{id}")
    public String editTask(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskService.getTaskById(id));
        return "task-edit";
    }

    // Mettre a jour une tache.
    @PostMapping("/tasks/update/{id}")
    public String updateTask(@PathVariable Long id, Task task) {
        // Modifier le titre et la description.
        taskService.updateTask(id, task);
        return "redirect:/tasks";
    }

    // Supprimer une tache.
    @GetMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    // Marquer une tache comme terminee.
    @GetMapping("/tasks/done/{id}")
    public String markAsDone(@PathVariable Long id) {
        taskService.markAsDone(id);
        return "redirect:/tasks";
    }
}
