package dio.taskmanager.infra.http.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import dio.taskmanager.application.output.TaskOutput;
import dio.taskmanager.domain.TaskStatus;

import java.util.List;
import java.util.Optional;

@JsonInclude(JsonInclude.Include.NON_ABSENT)
public record TaskResponse(String id, String title, String description, String status) {
    public static TaskResponse from(TaskOutput output) {
        return new TaskResponse(
                output.id(),
                output.title(),
                output.description().orElse(null),
                output.status()
        );
    }
}
