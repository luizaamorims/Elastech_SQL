package aulas_elas;

import javax.persistence.*;
import java.time.LocalDate;

    public class Aplicacao {
        public static void main(String[] args) {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
            EntityManager em = emf.createEntityManager();

            AutorDAOJPAImpl autorDAO = new AutorDAOJPAImpl(em);

            Autor autor = new Autor("Clarice Lispector", LocalDate.of(1920,12,10));
            autorDAO.salvar(autor);

        }
    }

