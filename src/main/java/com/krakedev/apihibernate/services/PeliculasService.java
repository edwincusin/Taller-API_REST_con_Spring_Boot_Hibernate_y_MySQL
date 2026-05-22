package com.krakedev.apihibernate.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.krakedev.apihibernate.entidades.Pelicula;
import com.krakedev.apihibernate.repository.PeliculaRepository;

@Service
public class PeliculasService {
	
	private final PeliculaRepository peliculaRepository;

	public PeliculasService(PeliculaRepository peliculaRepository) {
		this.peliculaRepository = peliculaRepository;
	}
	
	public Pelicula crear(Pelicula pelicula) {
		Pelicula pNueva=peliculaRepository.save(pelicula);
		return pNueva;
	}
	
	public List<Pelicula> listar(){
		return peliculaRepository.findAll();
	}
	
	public Pelicula buscarPorId(Long id) {
		return peliculaRepository.findById(id).orElse(null);
	}
	
	public Pelicula actualizar(Long id, Pelicula pelicula) {
		
		Pelicula existePel=buscarPorId(id);
		if(existePel!=null) {

	        pelicula.setId(id);//pasarle este set para que capture la id al actualziar
			return peliculaRepository.save(pelicula);
		}
		return null;		
	}
	
	public boolean eliminar(Long id) {
		
		Pelicula existePel=buscarPorId(id);
		if(existePel!=null) {
			peliculaRepository.deleteById(id);
			return true;
		}
		return false;
	}
	
	public List<Pelicula> buscarPorGenero(String genero){
		return peliculaRepository.findByGenero(genero);
	}
	
	public List<Pelicula> buscarPorDisponible(boolean disponible){
		return peliculaRepository.findByDisponible(disponible);
	}
	
	
	
}
