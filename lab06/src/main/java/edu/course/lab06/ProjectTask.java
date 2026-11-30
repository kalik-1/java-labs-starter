package edu.course.lab06;

public class ProjectTask implements Identifiable<String> {
        private String id;
        private String title;
        private String category;
        private int estimatedHours;
        private TaskStatus status;

        ProjectTask(String id, String title, String category, int estimatedHours, TaskStatus status) {
            this.id = id;
            this.title = title;
            this.category = category;
            this.estimatedHours = estimatedHours;
            this.status = status;
        }

        public String getId() {
            return this.id;
        }

        public String getTitle() {
            return this.title;
        }
        
        public String getCategory() {
            return this.category;
        }

        public int getEstimatedHours() {
            return this.estimatedHours;
        }

        public TaskStatus getStatus() {
            return this.status;
        }

        public String stringInfo() {
            return String.format("id: %s, title: %s, category: %s, estimatedHours: %d, status: %s", 
            this.id, this.title, this.category, this.estimatedHours, this.status.toString());
        }
}