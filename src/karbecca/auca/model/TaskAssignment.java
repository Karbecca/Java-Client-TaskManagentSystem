package karbecca.auca.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.UUID;

@Data
@Table(name = "TaskAssignments")
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TaskAssignment implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID assignmentId;

    private UUID taskId;

    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private User assignedTo;  // Updated to match the property name in User class

    @ManyToOne
    @JoinColumn(name = "assigned_by")
    private Admin assignedBy;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;

    private Timestamp assignedAt;
    private String deadline;
    private boolean completed;

    public TaskAssignment(UUID taskId, User assignedTo, Admin assignedBy, Timestamp assignedAt, String deadline, boolean completed) {
        this.taskId = taskId;
        this.assignedTo = assignedTo;
        this.assignedBy = assignedBy;
        this.assignedAt = assignedAt;
        this.deadline = deadline;
        this.completed = completed;
    }
}