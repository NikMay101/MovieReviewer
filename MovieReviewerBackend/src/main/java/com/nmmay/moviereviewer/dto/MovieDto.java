package com.nmmay.moviereviewer.dto;

/**
 * This class will serve as a response in the REST API and will be used to contain info that 
 * comprises a movie that may be reviewed by users.
 */
public class MovieDto {

	/** Serves as this movie's unique identifier. */
	private Long id;
	/** This movie's title. */
	private String name;
	/** This movie's director. */
	private String director;
	/** This movie's release year. */
	private short year;
	
	/**
	 * Constructor for this Movie, sets fields from parameters.
	 * @param id is the parameter for this Movie's id.
	 * @param name is the parameter for this Movie's name.
	 * @param director is the parameter for this Movie's director.
	 * @param year is the parameter for this Movie's release year.
	 */
	public MovieDto( Long id, String name, String director, short year ) {
		this.id = id;
		this.name = name;
		this.director = director;
		this.year = year;
	}
	
	/**
	 * Gets this Movie's id.
	 * @return the id field.
	 */
	public long getId() {
		return this.id;
	}
	
	/**
	 * Sets this Movie's id.
	 * @param id is the id to use for this Movie.
	 */
	public void setId( long id ) {
		this.id = id;
	}
	
	/**
	 * Gets this Movie's name.
	 * @return the name field.
	 */
	public String getName() {
		return this.name;
	}
	
	/**
	 * Sets this Movie's name.
	 * @param name is the name to use for this Movie.
	 */
	public void setName( String name ) {
		this.name = name;
	}
	
	/**
	 * Gets this Movie's director.
	 * @return returns the director field.
	 */
	public String getDirector() {
		return this.director;
	}
	
	/**
	 * Sets this Movie's director.
	 * @param director is the director to use for this Movie.
	 */
	public void setDirector( String director ) {
		this.director = director;
	}
	
	/**
	 * Gets this Movie's year.
	 * @return returns the year field.
	 */
	public short getYear() {
		return this.year;
	}
	
	/**
	 * Sets this Movie's year.
	 * @param year is the year to use for this Movie.
	 */
	public void setYear( short year ) {
		this.year = year;
	}
}
