package dio.taskmanager.infra.http.request;

import dio.taskmanager.application.input.CreateTaskInput;
import dio.taskmanager.application.input.UpdateTaskInput;
import dio.taskmanager.domain.TaskStatus;

import java.util.Optional;

public record UpdateTaskRequest(
        Optional<String> title,
        Optional<String> description,
        Optional<TaskStatus> status
) {
    public UpdateTaskInput toInput() {
        return new UpdateTaskInput(title, description, status);
    }
}
