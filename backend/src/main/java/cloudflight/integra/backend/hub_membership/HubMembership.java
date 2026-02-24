package cloudflight.integra.backend.hub_membership;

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
}
