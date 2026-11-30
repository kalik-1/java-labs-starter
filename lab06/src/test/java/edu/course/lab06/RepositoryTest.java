package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;

public class RepositoryTest {
    ProjectTask task1 = new ProjectTask("p1", "do math", "math", 2, TaskStatus.IN_PROCESS);
    ProjectTask task2 = new ProjectTask("p2", "do physics", "physics", 3, TaskStatus.COMPLETED);
    ProjectTask task3 = new ProjectTask("p3", "do cs", "computer science", 1, TaskStatus.EDITED);
    ProjectTask task4 = new ProjectTask("p4", "do java", "computer science", 666, TaskStatus.EDITED);

    Repository<String, ProjectTask> taskRepo = new Repository<>();

    @Test 
    void saveWorks() {
        taskRepo.save(task1);
        assertEquals(taskRepo.getById("p1"), task1);
    }

    @Test 
    void deleteWorks() {
        taskRepo.save(task1);
        taskRepo.save(task2);
        taskRepo.delete("p1");
        assertEquals(taskRepo.getById("p2"), task2);
        assertNull(taskRepo.getById("p1"));
    }

    @Test 
    void getAllWorks() {
        taskRepo.save(task1);
        taskRepo.save(task2);
        taskRepo.save(task3);
        assertEquals(taskRepo.getAll(), List.of(task1, task2, task3));
    }

}
