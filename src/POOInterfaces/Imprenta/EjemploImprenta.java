package POOInterfaces.Imprenta;

import POOInterfaces.Imprenta.Modeio.*;
import static POOInterfaces.Imprenta.Modeio.Genero.*;
import static POOInterfaces.Imprenta.Modeio.Imprimible.*;

public class EjemploImprenta {
    public static void main(String[] args) {

        Curriculo cv = new Curriculo(new Persona("Alan", "Alonso"),  "Ingeniero en Sistemas", "Resumen laboral...");
        cv.addExperiencia("Python")
        .addExperiencia("Analista de datos en la empresa Microsoft")
        .addExperiencia("Desarollo backend de datos")
        .addExperiencia("Automatización de empresas en desarrollo tecnológico")
        .addExperiencia("React");

        Libro libro = new Libro(new Persona("Erich", "Gamma"),
                "Patrones de diseños: Elem. Reusables POO", PROGRAMACION);
        libro.addPagina(new Pagina("Patrón Singleton"))
                .addPagina(new Pagina("Patrón Observer"))
                .addPagina(new Pagina("Patrón Factory"))
                .addPagina(new Pagina("Patrón Compositer"))
                .addPagina(new Pagina("Patrón Facade"));


        Informe informe = new Informe(new Persona("Alan", "Alonso"), new Persona("Martin", "Arriaga"), "Analisis de datos en curriculos de excel");
        imprimir(cv);
        imprimir(informe);
        imprimir(libro);

        imprimir(new Imprimible(){
            @Override
            public String imprimir() {
                return "Hola que tal, imprimiendo un objeto genérico de una clase anónima!";
            }
        });

        System.out.println(TEXTO_DEFECTO);
    }
}
