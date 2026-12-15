package edu.course.lab07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

public class DataAnalyticsTest {
    ProjectTask task1 = new ProjectTask("T-1", "Настройка авторизации", "backend", 8, TaskStatus.IN_PROCESS);
    ProjectTask task2 = new ProjectTask("T-2", "Верстка главной страницы", "frontend ", 5, TaskStatus.CREATED);
    ProjectTask task3 = new ProjectTask("T-3", "Оптимизация SQL-запросов", "backend", 7, TaskStatus.COMPLETED);
    ProjectTask task4 = new ProjectTask("T-4", "Написание unit-тестов", "Q&A", 3, TaskStatus.IN_PROCESS);
    ProjectTask task5 = new ProjectTask("T-5", "Интеграция платежного шлюза", " Backend ", 12, TaskStatus.CREATED);
    ProjectTask task6 = new ProjectTask("T-6", "Адаптация под мобильные экраны", "Frontend", 4, TaskStatus.COMPLETED);
    ProjectTask task7 = new ProjectTask("T-7", "Нагрузочное тестирование API", "q&a", 6, TaskStatus.IN_PROCESS);
    ProjectTask task8 = new ProjectTask("T-8", "Настройка CI/CD пайплайна", "DevOps", 10, TaskStatus.COMPLETED);

    Team teamEven = new Team("team Krolls", List.of(task2, task4, task6, task8));
    Team teamOdd = new Team("team Pigs", List.of(task1, task3, task5, task7));

    ArrayList<Team> SkypeSozvon = new ArrayList<>(List.of(teamEven, teamOdd));


    List<ProjectTask> tasks = new ArrayList<ProjectTask>(List.of(task1, task2, task3, task4));
    DataAnalytics util = new DataAnalytics();

    @Test
    void filtersByStatus() {
        ArrayList<ProjectTask> result = util.filterByStatus(tasks, TaskStatus.IN_PROCESS);
        assertEquals(result.size(), 2);
    }

    @Test
    void getUniquesCatsWorks() {
        List<String> result = util.getUniqueCategoriesSorted(tasks);
        assertEquals(result, List.of("backend", "frontend", "q&a")); //Q&A первый потому что в юникоде заглавные перед строчными (киба 1-й сем)
    }

    @Test
    void getAmountCatWorks() {
        long result = util.getAmountTasksCategorized(tasks, "backend");
        assertEquals(result, 2); //Q&A первый потому что в юникоде заглавные перед строчными (киба 1-й сем)
    }

    @Test
    void getEffortestWorks() {
        Optional<ProjectTask> result = util.getMaxEffortTask(tasks);
        assertTrue(result.isPresent());
        assertEquals(result.get().getEstimatedHours(), 8); 
    }

    @Test
    void sortEffortCategWorks() {
        ArrayList<ProjectTask> result = util.sortByEffortCategory(tasks);
        for(ProjectTask res : result) {
            System.out.println(res.getEstimatedHours() + " " + res.getCategory() + " " + res.getTitle() + " " + res.getStatus()); 
        }
        assertEquals(result.getFirst(), task4);
        assertEquals(result.getLast(), task1);
    }

    @Test
    void getAllTasksWorks() {
        List<ProjectTask> tasks = util.getTasksFromAllTeams(SkypeSozvon);
        assertEquals(tasks.size(), 8);
    }
}
