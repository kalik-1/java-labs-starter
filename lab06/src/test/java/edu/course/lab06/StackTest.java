package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;;

public class StackTest {
    ProjectTask task1 = new ProjectTask("p1", "do math", "math", 2, TaskStatus.IN_PROCESS);
    ProjectTask task2 = new ProjectTask("p2", "do physics", "physics", 3, TaskStatus.COMPLETED);
    ProjectTask task3 = new ProjectTask("p3", "do cs", "computer science", 1, TaskStatus.EDITED);
    ProjectTask task4 = new ProjectTask("p4", "do java", "computer science", 666, TaskStatus.EDITED);


    Stack<ProjectTask> newStack = new Stack<>();

    @Test 
    void pushWorks() {
        newStack.push(task1);
        assertEquals(newStack.peek(), task1);
    }
    
    @Test 
    void popWorks() {
        newStack.push(task1);
        newStack.push(task2);
        assertEquals(newStack.size(), 2);
        newStack.pop();
        assertEquals(newStack.size(), 1);
    }

    ArrayList<ProjectTask> taskList = new ArrayList<ProjectTask>(List.of(task1, task2, task3, task4));

    @Test
    void filterByStatusWorks() {
        assertEquals(Filters.filterByStatus(TaskStatus.CREATED, taskList), null);
        assertEquals(Filters.filterByStatus(TaskStatus.IN_PROCESS, taskList), List.of(task1));
        assertEquals(Filters.filterByStatus(TaskStatus.COMPLETED, taskList), List.of(task2));
    }

    @Test 
    void uniqueCategoriesWorks() {
        assertEquals(Set.of("physics", "math", "computer science").toString(), Filters.filterUniqueCategories(taskList));
    }
}
