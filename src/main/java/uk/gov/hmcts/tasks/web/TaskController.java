package uk.gov.hmcts.tasks.web;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import uk.gov.hmcts.tasks.service.TaskService;
import uk.gov.hmcts.tasks.web.dto.TaskCreateRequest;
import uk.gov.hmcts.tasks.web.dto.TaskResponse;
import uk.gov.hmcts.tasks.web.dto.TaskUpdateRequest;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public Page<TaskResponse> list(Pageable pageable) {
        return service.list(pageable);
    }

    @GetMapping("/{id}")
    public TaskResponse get(@PathVariable("id") Long id) {
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody TaskCreateRequest req) {
        return service.create(req);
    }

    @PutMapping("/{id}")
    public TaskResponse update(@PathVariable("id") Long id,
                               @Valid @RequestBody TaskUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }
}
