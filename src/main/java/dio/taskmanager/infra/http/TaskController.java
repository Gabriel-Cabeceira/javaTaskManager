package dio.taskmanager.infra.http;

import dio.taskmanager.application.*;
import dio.taskmanager.application.output.TaskOutput;
import dio.taskmanager.domain.TaskId;
import dio.taskmanager.infra.http.request.CreateTaskRequest;
import dio.taskmanager.infra.http.request.UpdateTaskRequest;
import dio.taskmanager.infra.http.response.TaskResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final CreateTaskUseCase createTaskUseCase;
    private final GetTaskUseCase getTaskUseCase;
    private final GetTaskByIdUseCase getTaskByIdUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    public TaskController(
            CreateTaskUseCase createTaskUseCase,
            GetTaskUseCase getTaskUseCase,
            GetTaskByIdUseCase getTaskByIdUseCase,
            UpdateTaskUseCase updateTaskUseCase,
            DeleteTaskUseCase deleteTaskUseCase
    ) {
        this.createTaskUseCase = createTaskUseCase;
        this.getTaskUseCase = getTaskUseCase;
        this.getTaskByIdUseCase = getTaskByIdUseCase;
        this.updateTaskUseCase = updateTaskUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    TaskResponse create(@RequestBody CreateTaskRequest request) {
        var input = request.toInput();
        TaskOutput output = createTaskUseCase.execute(input);
        return TaskResponse.from(output);
    }

    @GetMapping
    List<TaskResponse> getAllTasks() {
        return getTaskUseCase.execute().stream()
                .map(TaskResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    TaskResponse getTaskById(@PathVariable UUID id) {
        var output = getTaskByIdUseCase.execute(new TaskId(id));
        return TaskResponse.from(output);
    }

    @PatchMapping("/{id}")
    TaskResponse updateTask(
            @PathVariable UUID id,
            @RequestBody UpdateTaskRequest request
    ) {
        var output = updateTaskUseCase.execute(new TaskId(id), request.toInput());
        return TaskResponse.from(output);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    String deleteTask(@PathVariable UUID id) {
        deleteTaskUseCase.execute(new TaskId(id));
        return "Task deleted successfully";
    }

}
