package edu.course.lab07;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    public ArrayList<ProjectTask> filterByStatus(List<ProjectTask> tasks, TaskStatus status) {
        return tasks.stream()
            .filter(task -> task.getStatus().equals(status))
            .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<String> getUniqueCategoriesSorted(List<ProjectTask> tasks) {
        return tasks.stream()
            .map(task -> task.getCategory().toLowerCase().trim())
            .distinct()
            .sorted()
            .collect(Collectors.toCollection(ArrayList::new));
    }

    public long getAmountTasksCategorized(List<ProjectTask> tasks, String category) {
        return tasks.stream()
            .filter(task -> task.getCategory().equals(category.trim()))
            .count();
    }

    public Optional<ProjectTask> getMaxEffortTask(List<ProjectTask> tasks) {
        return tasks.stream()
            .max(Comparator.comparingInt(task -> task.getEstimatedHours()));
    }

    public ArrayList<ProjectTask> sortByEffortCategory(List<ProjectTask> tasks) {
        return tasks.stream()
            .sorted(Comparator.comparingInt(ProjectTask::getEstimatedHours)
                .thenComparing(task -> task.getCategory().trim().toLowerCase()))
            .collect(Collectors.toCollection(ArrayList::new));
    }

    //DOP
    public ArrayList<ProjectTask> getTasksFromAllTeams(List<Team> teams) {
        return teams.stream()
            .flatMap(team -> team.tasks().stream())
            .collect(Collectors.toCollection(ArrayList::new));
    }

}
