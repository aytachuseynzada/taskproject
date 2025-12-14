package task;

public class Task {
   private Integer id;
   private String title;
   private String description;
   private Boolean iscompleted;

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", iscompleted=" + iscompleted +
                '}';
    }

    public Task(Integer id, String title, String description, Boolean iscompleted) {
       this.id = id;
       this.title = title;
       this.description = description;
       this.iscompleted = iscompleted;
   }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getIscompleted() {
        return iscompleted;
    }

    public void setIscompleted(Boolean iscompleted) {
        this.iscompleted = iscompleted;
    }
    public void markAsCompleted(){
       this.iscompleted = true;
    }
}
