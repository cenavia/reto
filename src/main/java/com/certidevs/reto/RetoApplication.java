package com.certidevs.reto;

import com.certidevs.reto.entity.Proyecto;
import com.certidevs.reto.entity.Tarea;
import com.certidevs.reto.repository.ProyectoRepository;
import com.certidevs.reto.repository.TareaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class RetoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RetoApplication.class, args);
	}
    
	@Bean
	CommandLineRunner initData(ProyectoRepository proyectoRepository, TareaRepository tareaRepository) {
		return args -> {
			// Crear dos proyectos
			Proyecto p1 = new Proyecto("Proyecto Alpha", "Backend de API", LocalDate.now().minusDays(10), true);
			Proyecto p2 = new Proyecto("Proyecto Beta", "Frontend SPA", LocalDate.now().minusDays(30), false);

			proyectoRepository.saveAll(List.of(p1, p2));

			// Crear cinco tareas asociadas
			Tarea t1 = new Tarea("Diseñar entidades", "Definir modelos JPA", false, p1);
			Tarea t2 = new Tarea("Implementar repos", "Crear interfaces Spring Data", true, p1);
			Tarea t3 = new Tarea("Endpoints REST", "Controladores y DTOs", false, p1);
			Tarea t4 = new Tarea("Maquetación", "Componentes base", false, p2);
			Tarea t5 = new Tarea("Estado global", "Configurar store", true, p2);

			tareaRepository.saveAll(List.of(t1, t2, t3, t4, t5));

			// Probar métodos y consultas ProyectoRepository
			System.out.println("\n== Proyectos por nombre 'Proyecto Alpha' ==");
			proyectoRepository.findByNombre("Proyecto Alpha").forEach(System.out::println);

			System.out.println("\n== Proyectos por fecha de inicio = " + p2.getFechaInicio() + " ==");
			proyectoRepository.findByFechaInicio(p2.getFechaInicio()).forEach(System.out::println);

			System.out.println("\n== Proyectos activos ==");
			proyectoRepository.findActivos().forEach(System.out::println);

			// Probar métodos y consultas TareaRepository
			System.out.println("\n== Tareas por título 'Maquetación' ==");
			tareaRepository.findByTitulo("Maquetación").forEach(System.out::println);

			System.out.println("\n== Conteo tareas NO completadas ==");
			System.out.println(tareaRepository.countByCompletadaFalse());

			System.out.println("\n== Tareas por proyecto p1 ==");
			tareaRepository.findAllByProyectoId(p1.getId()).forEach(System.out::println);
		};
	}

}
