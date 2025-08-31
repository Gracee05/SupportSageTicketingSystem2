package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "permissions", uniqueConstraints = {
		@UniqueConstraint(columnNames = {"resource", "action"})
})
public class Permission {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long permissionID;

	@Column(nullable = false, length = 100)
	private String resource;

	@Column(nullable = false, length = 100)
	private String action;

	@Column(length = 500)
	private String description;

	public Long getPermissionID() {
		return permissionID;
	}

	public void setPermissionID(Long permissionID) {
		this.permissionID = permissionID;
	}

	public String getResource() {
		return resource;
	}

	public void setResource(String resource) {
		this.resource = resource;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}


