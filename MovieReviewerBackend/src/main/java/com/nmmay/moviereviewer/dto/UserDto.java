package com.nmmay.moviereviewer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Data Transfer Object for the Users.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
	
	/** Serves as each user's unique identifier. */
	private Long id;
	/** The username for this user. */
	private String username;
	/** The email for this user. */
	private String email;
	/** The list of roles this user has. */
	private List<String> role; // Names of the role
	/** The password of this user. */
	private String password;
}

