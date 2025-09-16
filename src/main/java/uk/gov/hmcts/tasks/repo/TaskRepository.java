package uk.gov.hmcts.tasks.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.gov.hmcts.tasks.domain.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
