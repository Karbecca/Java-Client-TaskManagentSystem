package karbecca.auca.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Tasks")
public class Task implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID taskId;

    private String title;
    private String description;
    private String category;
    private String priority;
    private String status;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private Admin createdBy;

    @OneToMany(mappedBy = "task")
    private List<TaskAssignment> taskAssignments;

    private Timestamp createdAt;

    // Constructors, getters, and setters
}
