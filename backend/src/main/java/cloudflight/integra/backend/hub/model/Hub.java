package cloudflight.integra.backend.hub.model;

import cloudflight.integra.backend.hub_membership.model.HubMembership;
import jakarta.persistence.*;
import org.hibernate.annotations.Formula;

import java.util.List;

@Entity
@Table(name= "hubs")
public class Hub {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String icon;

    @OneToMany(mappedBy = "hub", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HubMembership> memberships;

    @Formula("(SELECT COUNT(*) FROM hub_memberships hm WHERE hm.hub_id = id)")
    private long memberCount;

    public Hub() {}

    public Hub(Long id, String name, String description, String icon) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.icon = icon;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    public List<HubMembership> getMemberships() { return this.memberships; }
    public long getMemberCount() {
        return memberCount;
    }
}
