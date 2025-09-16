package uk.gov.hmcts.tasks.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import uk.gov.hmcts.tasks.domain.Task;
import uk.gov.hmcts.tasks.domain.TaskStatus;
import uk.gov.hmcts.tasks.repo.TaskRepository;
import uk.gov.hmcts.tasks.web.dto.TaskCreateRequest;
import uk.gov.hmcts.tasks.web.dto.TaskResponse;
import uk.gov.hmcts.tasks.web.dto.TaskUpdateRequest;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Page<TaskResponse> list(Pageable pageable) {
        return repo.findAll(pageable).map(this::toResponse);
    }

    public TaskResponse get(Long id) {
        Task task = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Task " + id + " not found"));
        return toResponse(task);
    }

    public TaskResponse create(TaskCreateRequest req) {
        Task t = Task.builder()
                .title(req.title())
                .description(req.description())
                .status(req.status() != null ? req.status() : TaskStatus.PENDING)
                .dueAt(req.dueAt())
                .build();
        return toResponse(repo.save(t));
    }

    public TaskResponse update(Long id, TaskUpdateRequest req) {
        Task t = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Task " + id + " not found"));
        t.setTitle(req.title());
        t.setDescription(req.description());
        if (req.status() != null) {
            t.setStatus(req.status());
        }
        t.setDueAt(req.dueAt());
        return toResponse(repo.save(t));
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Task " + id + " not found");
        }
        repo.deleteById(id);
    }

    private TaskResponse toResponse(Task t) {
        return new TaskResponse(
                t.getId(),
                t.getTitle(),
                t.getDescription(),
                t.getStatus(),
                t.getDueAt(),
                t.getCreatedAt()
        );
    }
}
