package aplication;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import aplication.Entity.articulos;
import aplication.repositorios.repo_articulos;

@SpringBootApplication
public class FerreteriaApplication  implements CommandLineRunner {

	@Autowired
	private repo_articulos repo_articulos;

	public static void main(String[] args) {
		SpringApplication.run(FerreteriaApplication.class, args);
	}


	@Override
	public void run (String... args) throws Exception {
	
		System.out.println("Hola Mundo");

		List<articulos> listaArticulos = repo_articulos.findAll();

		listaArticulos.stream().forEach(articulo -> {
			System.out.println("articulo: " + articulo.toString());
		});
	
	}

}
