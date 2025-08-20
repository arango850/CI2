package com.example;

import java.util.List;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.example.beans.BeanA;
import com.example.model.Game;
import com.example.services.IGameService;

@Configurable
@ComponentScan(basePackages = "com.example")
public class Main {
    public static void main(String[] args) {
        //xml :ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        ApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
        BeanA bean = (BeanA) context.getBean("beanA");
        System.out.println(bean.getMessage());

        IGameService gameService = (IGameService) context.getBean("gameServiceImpl");

        Game miJuego = new Game(1, "Juego de Ejemplo", "Descripción del juego");
        gameService.save(miJuego);

        List<Game> juegos = gameService.findAll();
        for (Game juego : juegos) {
            System.out.println(juego.toString());
        }

    }
}
