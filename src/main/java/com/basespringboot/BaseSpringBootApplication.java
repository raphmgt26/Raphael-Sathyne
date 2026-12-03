package com.basespringboot;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.basespringboot.entity.FilmEntity;
import com.basespringboot.entity.SeanceEntity;
import com.basespringboot.entity.UserEntity;
import com.basespringboot.repository.FilmRepository;
import com.basespringboot.repository.SeanceRepository;
import com.basespringboot.repository.UserRepository;

@SpringBootApplication
public class BaseSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(BaseSpringBootApplication.class, args);
    }

    @Bean
    public CommandLineRunner initDatabase(
            FilmRepository filmRepository,
            SeanceRepository seanceRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        return new CommandLineRunner() {
            public void run(String... args) throws Exception {
                if (userRepository.count() == 0) {
                    UserEntity admin = new UserEntity();
                    admin.setEmail("admin@cinema.fr");
                    admin.setPassword(passwordEncoder.encode("cinema2026"));
                    admin.setRole("ROLE_ADMIN");
                    userRepository.save(admin);
                }

                if (filmRepository.count() == 0) {
                    FilmEntity film1 = new FilmEntity();
                    film1.setTitre("Interstellar");
                    film1.setRealisateur("Christopher Nolan");
                    film1.setDureeMinutes(169);
                    film1.setGenre("Science-Fiction");
                    filmRepository.save(film1);

                    FilmEntity film2 = new FilmEntity();
                    film2.setTitre("Inception");
                    film2.setRealisateur("Christopher Nolan");
                    film2.setDureeMinutes(148);
                    film2.setGenre("Thriller");
                    filmRepository.save(film2);

                    SeanceEntity seance1 = new SeanceEntity();
                    seance1.setSalle("Salle 1");
                    seance1.setHoraire(LocalDateTime.of(2026, 12, 15, 20, 30));
                    seance1.setNombrePlaces(150);
                    seance1.setFilm(film1);
                    seanceRepository.save(seance1);

                    SeanceEntity seance2 = new SeanceEntity();
                    seance2.setSalle("Salle IMAX");
                    seance2.setHoraire(LocalDateTime.of(2026, 12, 16, 18, 0));
                    seance2.setNombrePlaces(220);
                    seance2.setFilm(film2);
                    seanceRepository.save(seance2);
                }
            }
        };
    }
}