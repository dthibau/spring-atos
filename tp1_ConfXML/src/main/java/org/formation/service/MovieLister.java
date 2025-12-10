package org.formation.service;

import java.util.List;
import java.util.stream.Collectors;

import org.formation.dao.MovieDAO;
import org.formation.model.Movie;
import org.springframework.stereotype.Service;


@Service
public class MovieLister {

	private final MovieDAO movieDao;
	
	
	public MovieLister(MovieDAO movieDao) {
		super();
		this.movieDao = movieDao;
	}


	public List<Movie> moviesDirectedBy(String director) {
		List<Movie> allMovies = movieDao.findAll();
		
		  return allMovies.stream()
		              .filter(m -> m.getDirector().equalsIgnoreCase(director))
		              .collect(Collectors.toList()) ;
	}
}
