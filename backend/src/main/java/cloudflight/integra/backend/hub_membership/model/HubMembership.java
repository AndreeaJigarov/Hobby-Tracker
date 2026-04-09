package cloudflight.integra.backend.hub_membership.model;

import cloudflight.integra.backend.hub.model.Hub;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "hub_memberships", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "hub_id"}))
public class HubMembership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @ManyToOne
    @JoinColumn(name = "hub_id")
    private Hub hub;

    private LocalDateTime joinedAt;

    public HubMembership() {}

    public HubMembership(Long userId, Hub hub) {
        this.userId = userId;
        this.hub = hub;
        this.joinedAt = LocalDateTime.now();
    }

    public Long getId() { return this.id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return this.userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Hub getHub() { return this.hub; }
    public void setHub(Hub hub) { this.hub = hub; }
    public LocalDateTime getJoinedAt() { return this.joinedAt; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
}
