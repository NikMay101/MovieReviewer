package com.nmmay.moviereviewer.dto;

/** 
 * This class will be used as a response with the REST API and will be used to
 * represent a review made by a user of MovieReviewer.
 */
public class ReviewDto {
	/** Serves as this Review's unique identifier. */
	private Long id;
	/** Serves as this Review's user (author). */
	private String user;
	/** Serves as this Review's text. */
	private String body;
	/** Serves as this Review's rating. */
	private short rating;
	/** Serves as this Review's Movie. */
	private String movie;
	
	/**
	 * Constructor for this Review, sets fields from parameters.
	 * @param id is the parameter for this Review's id.
	 * @param user is the parameter for this Review's user.
	 * @param body is the parameter for this Review's body.
	 * @param rating is the parameter for this Review's rating.
	 * @param movie is the parameter for this Review's movie.
	 */
	public ReviewDto( Long id, String user, String body, short rating, String movie ) {
		this.id = id;
		this.user = user;
		this.body = body;
		this.rating = rating;
		this.movie = movie;
	}
	
	/**
	 * Gets this Review's id.
	 * @return the id field.
	 */
	public Long getId() {
		return this.id;
	}
	
	/**
	 * Sets this Review's id.
	 * @param id is the id to set for this Review.
	 */
	public void setId( Long id ) {
		this.id = id;
	}
	
	/**
	 * Gets this Review's user.
	 * @return the user field.
	 */
	public String getUser() {
		return this.user;
	}
	
	/**
	 * Sets this Review's user.
	 * @param user is the user to set for this Review.
	 */
	public void setUser( String user ) {
		this.user = user;
	}
	
	/**
	 * Gets this Review's body.
	 * @return the body field.
	 */
	public String getBody() {
		return this.body;
	}
	
	/**
	 * Sets this Review's body.
	 * @param body is the body to set for this Review.
	 */
	public void setBody( String body ) {
		this.body = body;
	}
	
	/**
	 * Gets this Review's rating.
	 * @return the rating field.
	 */
	public short getRating() {
		return this.rating;
	}
	
	/**
	 * Sets this Review's rating.
	 * @param rating is the rating to set for this user.
	 */
	public void setRating( short rating ) {
		this.rating = rating;
	}
	
	/**
	 * Gets this Review's movie.
	 * @return get the movie field.
	 */
	public String getMovie() {
		return this.movie;
	}
	
	/**
	 * Sets this Review's movie.
	 * @param movie is the movie to set for this Review.
	 */
	public void setMovie( String movie ) {
		this.movie = movie;
	}

}
