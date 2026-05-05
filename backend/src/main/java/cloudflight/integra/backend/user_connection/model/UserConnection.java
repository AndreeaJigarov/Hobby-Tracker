package cloudflight.integra.backend.user_connection.model;

import cloudflight.integra.backend.models.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "user_connections",
    uniqueConstraints = @UniqueConstraint(columnNames = {"requester_id", "target_id"})
)
public class UserConnection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "requester_id", nullable = false)
    private User requester;

    @ManyToOne(optional = false)
    @JoinColumn(name = "target_id", nullable = false)
    private User target;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public UserConnection() {
    }

    public UserConnection(User requester, User target) {
        this.requester = requester;
        this.target = target;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getRequester() {
        return requester;
    }

    public void setRequester(User requester) {
        this.requester = requester;
    }

    public User getTarget() {
        return target;
    }

    public void setTarget(User target) {
        this.target = target;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

