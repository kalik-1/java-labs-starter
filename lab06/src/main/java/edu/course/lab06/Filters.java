package edu.course.lab06;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Filters {

    public static ArrayList<ProjectTask> filterByStatus(TaskStatus filterStatus, ArrayList<ProjectTask> tasks) {
        final Map<TaskStatus, ArrayList<ProjectTask>> filterMap = new HashMap<>();
        for(ProjectTask task : tasks) {
            if(filterMap.get(task.getStatus()) == null) {
                filterMap.put(task.getStatus(), new ArrayList<ProjectTask>(List.of(task)));
            }
            else {
                filterMap.get(task.getStatus()).add(task);
            }
        }
        return(filterMap.get(filterStatus));
    }

    public static String filterUniqueCategories(ArrayList<ProjectTask> tasks) {
        Set<String> uniqueCategories = new HashSet<>();
            for(int i = 0; i < tasks.size(); i++) {
                uniqueCategories.add(tasks.get(i).getCategory());
            }
            return uniqueCategories.toString();
    }
}
