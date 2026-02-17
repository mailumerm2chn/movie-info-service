package io.capgemini.movie_info_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.capgemini.movie_info_service.models.Movie;
import io.capgemini.movie_info_service.models.MovieSummary;

@RestController
@RequestMapping("/movies")
public class MovieResource {

	@Value("${api.key}")
	private String apiKey;

	@Autowired
	RestTemplate restTemplate;

// Don't uncomment the following as this website is blocked and access to this site will lead to certification errors
//	@RequestMapping("/{movieId}")
//	public Movie getMovieInfo(@PathVariable("movieId") String movieId) {
//
////		MovieSummary movieSummary = restTemplate.getForObject(
////				"https://api.themoviedb.org/3/movie/100?api_key=e2fceb59d849ddf5f05431e71ee18f8d", MovieSummary.class);
//		MovieSummary movieSummary = restTemplate.getForObject(
//				"https://api.themoviedb.org/3/movie/" + movieId + "?api_key=" + apiKey, MovieSummary.class);
//		return new Movie(movieId, movieSummary.getOverview());
//	}
	
	@RequestMapping("/{movieId}")
	public Movie getMovieInfo(@PathVariable("movieId") String movieId) {
		return new Movie(movieId, "Test name");
	}
}
