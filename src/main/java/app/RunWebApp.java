package app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationListener; // Adicione esta linha
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.event.ContextRefreshedEvent;

import repository.ProdutoRepository;
import repository.UsuarioRepository;

@SpringBootApplication
@ComponentScan(basePackages = {"controller", "service", "repository", "util"})
public class RunWebApp implements ApplicationListener<ContextRefreshedEvent> {

    @Autowired
    private ProdutoRepository produtoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public static void main(String[] args) {
        SpringApplication.run(RunWebApp.class, args);
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        usuarioRepository.criarTabela();
        produtoRepository.criarTabela();
    }
}
