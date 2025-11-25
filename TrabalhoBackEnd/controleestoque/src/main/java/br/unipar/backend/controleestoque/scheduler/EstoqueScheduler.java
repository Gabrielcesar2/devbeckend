package br.unipar.backend.controleestoque.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EstoqueScheduler {

    // Método que será executado a cada 1 hora (em milissegundos)
    // Para que isso funcione, adicione @EnableScheduling na classe ControleEstoqueApplication
    @Scheduled(fixedRate = 3600000)
    public void verificarEstoqueBaixo() {
        System.out.println("Scheduler: Verificando produtos com estoque baixo...");
        // Implementar lógica de serviço aqui
    }
}