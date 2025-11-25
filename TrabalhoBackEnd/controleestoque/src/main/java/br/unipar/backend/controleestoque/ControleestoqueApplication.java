package br.unipar.backend.controleestoque;
// ...
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication // Apenas a anotação padrão
@EnableScheduling
public class ControleestoqueApplication {

	public static void main(String[] args) {
		SpringApplication.run(ControleestoqueApplication.class, args);
	}
}