package cloudflight.integra.backend.hub.model;


public record HubDto(Long id, String name, String description, String icon, long memberCount, boolean isMember) {}
